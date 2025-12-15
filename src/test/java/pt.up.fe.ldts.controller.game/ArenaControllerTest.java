package pt.up.fe.ldts.controller.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pt.up.fe.ldts.Game;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Wall;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;

//esta linha já inclui o verify, mock, when, etc.
import static org.mockito.Mockito.*;

public class ArenaControllerTest {
    private ArenaController controller;
    private Arena arena;
    private Game game;

    @BeforeEach
    void setUp() {
        //mocks : aqui criamos versões falsas da Arena e da GUI
        arena = mock(Arena.class);
        game = Mockito.mock(Game.class);

        //controller: aqui instanciamos o verdadeiro Controller com a Arena falsa
        controller = new ArenaController(arena);

        //configurar comportamento básico do Heroi para os testes não falharem por NullPointer
        Hero hero = new Hero(10, 10);
        when(arena.getHero()).thenReturn(hero);
        when(arena.isInBounds(any(Position.class))).thenReturn(true);
    }

    @Test
        //aqui vamos testar se o jogo adiciona uma torre quando carregamos 'Enter'
    void testAddTowerOnSelect() throws IOException {
        //preparation
        //criamos um hero falso (mock)
        //o nosso hero está na posição (5, 5)
        Hero hero = mock(Hero.class);
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(arena.getHero()).thenReturn(hero);

        //criamos uma parede
        Wall wall = new Wall(5, 5);
        // criamos uma lista com essa parede
        List<Wall> walls = new ArrayList<>();
        walls.add(wall);

        // dizemos à Arena para devolver essa lista quando pedirem as paredes
        when(arena.getWalls()).thenReturn(walls);

        // também precisamos de simular que há dinheiro suficiente
        when(arena.addTower(any(Tower.class))).thenReturn(true);

        //a posição (5,5) não está ocupada (pode construir)
        when(arena.isOccupied(new Position(5, 5))).thenReturn(false);

        //when
        //o user pressiona SELECT
        controller.step(game, GUI.ACTION.SELECT, 100);

        //verification
        //verificamos se o méthod addTower foi chamado na Arena
        //any(Tower.class) indica que qualquer torre pode ser construída, tanto faz
        verify(arena, times(1)).addTower(any(Tower.class));
        assert(walls.isEmpty());
    }

    @Test
        //aqui testamos se o herói anda para cima quando carregas na seta 'Cima'
    void testMoveHeroUp() throws IOException {
        //preparation
        //criamos um herói falso na posição (5,5)
        Hero hero = mock(Hero.class);
        Position initialPos = new Position(5, 5);

        when(hero.getPosition()).thenReturn(initialPos);
        when(arena.getHero()).thenReturn(hero);

        //a lógica do movimento:
        //o Controller vai calcular: "Se estou em (5,5), 'Cima' é (5,4)".
        //antes de mover, ele pergunta à Arena: "O (5,4) é uma parede?".
        //aqui nós dizemos: "Não, o (5,4) é caminhável (isEmpty = true)".
        when(arena.isInBounds(argThat(pos -> pos.getY() == 4))).thenReturn(true);
        // action - movemos o controller para cima
        controller.step(game, GUI.ACTION.UP, 100);

        // verification

        //verificamos se o méthod 'setPosition' do herói foi chamado.
        //o 'argThat(...)' é um verificador inteligente. ele confirma:
        //"a nova posição que foi passada tem o y igual a 4?"
        verify(hero, times(1)).setPosition(argThat(pos -> pos.getY() == 4));
    }

    @Test
    void testEnemiesMoveOnStep() throws IOException {
        //preparation
        long time = 1000;
        //(já está feito no setUp: temos controller, arena mockada e game mockado)

        //action
        //simulamos um passo do jogo onde o utilizador NÃO carregou em nada (NONE)
        controller.step(game, GUI.ACTION.NONE, time);

        //verification
        //verificamos se o controller chamou o méthod moveEnemies() na arena
        verify(arena, times(1)).moveEnemies();
    }

    @Test
    void testCannotBuildOnOccupiedCell() throws IOException {
        when(arena.getWalls()).thenReturn(new ArrayList<>());

        controller.step(game, GUI.ACTION.SELECT, 100);

        // Garantimos que o addTower NUNCA foi chamado
        verify(arena, never()).addTower(any());
    }

    @Test
    void testMoveHeroToWall() throws IOException {
        Hero hero = mock(Hero.class);
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(arena.getHero()).thenReturn(hero);

        // Dizemos que a posição (5, 4) NÃO é válida (parede ou fora do mapa)
        when(arena.isInBounds(argThat(pos -> pos.getY() == 4))).thenReturn(false);
        // ou when(arena.isEmpty(...)).thenReturn(false);
        controller.step(game, GUI.ACTION.UP, 100);

        // Verification
        // Garantimos que o setPosition NUNCA foi chamado
        verify(hero, never()).setPosition(any());
    }

    @Test
    void testEnemyMovementTiming() throws IOException {
        // Testar limite inferior (400ms) - NÃO deve mover
        controller.step(game, GUI.ACTION.NONE, 400);
        verify(arena, never()).moveEnemies();

        // Testar limite superior (501ms) - DEVE mover
        controller.step(game, GUI.ACTION.NONE, 501);
        verify(arena, times(1)).moveEnemies();
    }

    @Test
    void testTowerAttackRangeAndDamage() throws IOException {
        // Preparar cenário para testar Dano (5) e Alcance (3)
        Tower tower = new Tower(10, 10);

        Enemy closeEnemy = mock(Enemy.class);
        when(closeEnemy.getPosition()).thenReturn(new Position(12, 10)); // Distância 2

        Enemy farEnemy = mock(Enemy.class);
        when(farEnemy.getPosition()).thenReturn(new Position(14, 10)); // Distância 4

        when(arena.getTowers()).thenReturn(List.of(tower));
        when(arena.getEnemies()).thenReturn(Arrays.asList(closeEnemy, farEnemy));

        // Executar passo com tempo suficiente
        controller.step(game, GUI.ACTION.NONE, 600);

        // O inimigo perto deve levar exatamente 5 de dano (Mata o mutante do dano)
        verify(closeEnemy, times(1)).decreaseHealth(5);

        // O inimigo longe não deve levar dano (Mata o mutante do alcance)
        verify(farEnemy, never()).decreaseHealth(anyInt());
    }

    @Test
    void testBuildTowerNoMoney() throws IOException {
        // Preparar parede
        Wall wall = new Wall(10, 10);
        List<Wall> walls = new ArrayList<>();
        walls.add(wall);

        Hero hero = mock(Hero.class);
        when(hero.getPosition()).thenReturn(new Position(10, 10));
        when(arena.getHero()).thenReturn(hero);

        when(arena.getWalls()).thenReturn(walls);
        // Simular SEM dinheiro
        when(arena.addTower(any(Tower.class))).thenReturn(false);

        controller.step(game, GUI.ACTION.SELECT, 100);

        // A parede NÃO deve ser removida
        assert(walls.size() == 1);
    }
}