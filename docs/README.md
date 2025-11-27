# LDTS_T05_G02 - TOWER DEFENSE

Um jogo de estratégia clássico onde o objetivo é impedir que ondas de inimigos cheguem à base. O jogador deve gerir os seus recursos (dinheiro) para posicionar torres defensivas no mapa, criando um labirinto mortal para os adversários.

Este projeto foi desenvolvido por Tiago Meireles (*up20240364@fe.up.pt*), Miguel Frias (*up202406974@fe.up.pt*) e João Lufinha (*up202406972@fe.up.pt*) para LDTS 2024/25.

### IMPLEMENTED FEATURES

- **Menu Principal** - O jogo inicia com um menu interativo que permite começar o jogo ou sair.
- **Movimento do Cursor** - O jogador controla um cursor ('X') usando as setas do teclado para navegar pela Arena.
- **Construção de Torres** - Ao pressionar 'Enter' (Select) numa posição vazia, o jogador constrói uma Torre, gastando dinheiro.
- **Inimigos** - Inimigos aparecem e movem-se pelo mapa.
- **Sistema de Colisões** - O cursor não pode atravessar os limites e não se podem construir torres em cima de outras.
- **Carregamento de Mapa** - O nível é lido a partir de um ficheiro de texto, permitindo desenhar o mapa facilmente.

> [SCREENSHOT 1 DO MENU AQUI - ex: ![Menu](../docs/Menu_Principal.png)]
> [SCREENSHOT 2 DO JOGO AQUI - ex: ![Gameplay](../docs/Jogo.png)]

### PLANNED FEATURES

- **Disparo das Torres** - Implementar a lógica de projéteis e dano real aos inimigos.
- **Game Over** - Ecrã de derrota quando um inimigo chega à base.
- **Diferentes Tipos de Torres** - Torres com alcances e danos diferentes.
- **Tower Upgrades** - Possibilidade de melhorar as torres existentes. 

### DESIGN

#### SEPARAÇÃO DA LÓGICA DO JOGO DA INTERFACE GRÁFICA

**Problem in Context**
Inicialmente, a lógica de desenhar o mapa e a lógica de mexer os bonecos poderiam ficar misturadas na mesma classe. Isto tornaria o código difícil de ler e, pior ainda, **impossível de testar automaticamente**, pois os testes falhariam ao tentar abrir janelas gráficas sem ecrã.

**The Pattern**
Aplicámos o padrão **Model-View-Controller (MVC)**. Este padrão separa os dados (Model), a representação visual (View) e a lógica de controlo (Controller).

**Implementation**
- **Model:** Guarda apenas os dados (ex: `Arena`, `Position`, `Tower`).
- **View:** Sabe apenas desenhar (ex: `ArenaViewer`, `LanternaGUI`).
- **Controller:** Sabe apenas receber input e alterar o Model (ex: `ArenaController`).

A estrutura de classes pode ser vista no diagrama UML abaixo:

![Diagrama UML](uml.png)

As classes podem ser encontradas em:
- [Arena](../src/main/java/pt/up/fe/ldts/model/game/arena/Arena.java)
- [ArenaViewer](../src/main/java/pt/up/fe/ldts/view/game/ArenaViewer.java)
- [ArenaController](../src/main/java/pt/up/fe/ldts/controller/game/ArenaController.java)

**Consequences**
- Facilidade de Teste: Conseguimos testar o `ArenaController` usando Mocks da GUI e da Arena.
- Organização: Cada classe tem uma responsabilidade única (Single Responsibility Principle).

------

#### TRANSIÇÃO ENTRE MENU E JOGO

**Problem in Context**
O jogo precisa de ter comportamentos diferentes dependendo se estamos no Menu ou a Jogar.

**The Pattern**
Aplicámos o padrão **State**. O jogo delega o comportamento atual para um objeto `State`. Quando queremos mudar de ecrã, basta trocar o objeto State ativo.

**Implementation**
Temos uma classe abstrata `State` e subclasses concretas `MenuState` e `GameState`.

- [State](../src/main/java/pt/up/fe/ldts/states/State.java)
- [GameState](../src/main/java/pt/up/fe/ldts/states/GameState.java)
- [MenuState](../src/main/java/pt/up/fe/ldts/states/MenuState.java)

**Consequences**
- O código do Loop Principal (`Game.java`) fica muito simples e limpo.
- É essencial adicionar novos estados (como "Settings" ou "GameOver") sem estragar o código existente.

### KNOWN CODE SMELLS

- **Feature Envy (Opcional):** O `ArenaViewer` acede a muitos dados internos da `Arena` (listas de inimigos, torres, herói) para os desenhar. Poderia ser refatorado.
- **Long Parameter List:** Alguns construtores de Elementos recebem muitos parâmetros de posição e atributos.

### TESTING

![Screenshot do Coverage](coverage.png)

### SELF-EVALUATION

- Tiago Meireles: 33.3%
- Miguel Frias: 33.3%
- João Pereira: 33.3%