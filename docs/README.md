# LDTS_T05_G02 - TOWER DEFENSE

Um jogo de estratégia onde o objetivo é impedir que ondas de inimigos cheguem à base. O jogador deve gerir os seus recursos (dinheiro) para posicionar torres defensivas no mapa, criando um labirinto mortal para os adversários.

Este projeto foi desenvolvido por Tiago Meireles (*up20240364@fe.up.pt*), Miguel Frias (*up202406974@fe.up.pt*) e João Pereira (*up202406972@fe.up.pt*) para LDTS 2024/25.

## IMPLEMENTED FEATURES

### Menus e Navegação
- **Menu Principal:** Permite iniciar o jogo ou sair da aplicação.
- **Game Over:** O jogo deteta quando a vida da base chega a zero, terminando a sessão.

### Gameplay
- **Carregamento de Nível:** O mapa do jogo é carregado dinamicamente a partir de um ficheiro de texto, permitindo desenhar o layout (paredes, spawn, base) facilmente.
- **Construção de Torres:** O jogador gasta moedas para posicionar torres estrategicamente no mapa.
- **Sistema de Economia:** Matar inimigos recompensa o jogador com dinheiro. Se não houver dinheiro suficiente, a construção é bloqueada.
- **Inimigos Inteligentes (Pathfinding):** Os inimigos utilizam um algoritmo de busca (BFS) para encontrar o caminho mais curto entre o Spawn e a Base, desviando-se das paredes e torres.
- **Variedade de Inimigos:** - *Goblin (A):* Rápido e fraco.
    - *Orc (B):* Velocidade média e resistente.
    - *Boss (C):* Lento e muito forte.
- **Diferentes Estratégias de Torres:**
    - *Simple Tower (T):* Custo baixo e dano médio.
    - *Rapid Fire (R):* Dispara muito rápido e dano baixo.
    - *Sniper (S):* Custo alto, alcance longo e dano elevado.

## PLANNED FEATURES

- **Seleção de Mapas:** Permitir ao jogador escolher entre diferentes níveis de dificuldade no menu inicial.
- **Ecrã de Vitória:** Implementar um estado específico de vitória quando todas as ondas são derrotadas.
- **Animações de Projéteis:** Visualizar os tiros das torres a viajar até aos inimigos.

---

## DESIGN

### 1. Architectural Pattern: Model-View-Controller (MVC)
**Problem in Context:**
A lógica do jogo (regras, dados) não deve estar misturada com a interface gráfica (Lanterna). Misturar ambas tornaria o código difícil de ler e impossível de testar unitariamente.

**The Pattern:**
Separamos o código em três camadas:
- **Model:** Guarda os dados (ex: `Arena`, `Enemy`, `Tower`). Não sabe desenhar nem recebe input.
- **View:** Apenas desenha o modelo no ecrã (ex: `ArenaViewer`, `EnemyViewer`).
- **Controller:** Gere a lógica, processa o input do utilizador e atualiza o modelo (ex: `ArenaController`, `MenuController`).

**Consequences:**
Permite testar a lógica do jogo isoladamente (usando Mocks para a GUI) e facilita a alteração da interface gráfica sem partir a lógica.

### 2. State Pattern
**Problem in Context:**
O jogo tem comportamentos distintos (Menu e Jogo). Usar uma série de `if (estado == MENU)` no loop principal seria confuso e violaria o princípio *Open/Closed*.

**The Pattern:**
Implementámos o padrão **State**. O controlador principal do jogo (`Game.java`) delega o comportamento para o estado atual.
- Classes: `State<T>`, `MenuState`, `GameState`.

**Consequences:**
A transição entre o Menu e o Jogo é gerida de forma limpa, trocando apenas o objeto ativo no controlador principal.

### 3. Strategy Pattern
**Problem in Context:**
Queríamos ter vários tipos de torres (`Simple`, `RapidFire`, `Sniper`) com comportamentos de ataque diferentes. Usar herança ou switch-cases na classe `Tower` tornaria a classe difícil de manter.

**The Pattern:**
Usámos o padrão **Strategy**. A classe `Tower` tem um campo `AttackStrategy`. O comportamento do ataque é delegado para a estratégia concreta.
- Classes: `AttackStrategy` (interface), `SimpleAttackStrategy`, `SniperAttackStrategy`.

**Consequences:**
Podemos adicionar novos tipos de torres no futuro apenas criando uma nova classe de estratégia, sem alterar o código base da `Tower`.

### 4. Factory Pattern (via Loader)
**Problem in Context:**
A criação da `Arena` envolve instanciar paredes, definir posições de spawn e configurar inimigos iniciais, o que tornaria o construtor da Arena demasiado complexo.

**The Pattern:**
Criámos o `ArenaLoader`, que atua como uma fábrica. Ele lê um ficheiro de texto, interpreta os símbolos e constrói o objeto `Arena` pronto a usar.

---

## UML DIAGRAM

![Diagrama UML](docs/img/uml.png)

---

## KNOWN CODE SMELLS AND REFACTORING

#### Refactoring Realizado:
- **Large Method (step):** O método `step()` do `ArenaController` foi refatorado. Extraímos lógica complexa para métodos auxiliares privados como `moveEnemies()`, `towerAttack()` e `verifyMonsterDeaths()`, melhorando a legibilidade.
- **Feature Envy:** Criámos visualizadores específicos (`EnemyViewer`, `TowerViewer`) em vez de deixar o `ArenaViewer` desenhar tudo, reduzindo o acoplamento.

#### Code Smells Atuais:
- **Long Parameter List:** O construtor da classe `Enemy` recebe muitos parâmetros (`x`, `y`, `hp`, `reward`, `damage`, `speed`, `symbol`). Isto deve-se à necessidade de configurar diferentes tipos de inimigos. Uma solução futura seria implementar um *EnemyBuilder* ou ficheiros de configuração de inimigos.

---

---

## 🛡️ QUALITY ASSURANCE & TESTING

Para garantir a confiabilidade e robustez do jogo, implementámos uma estratégia de testes abrangente utilizando **JUnit 5**, **Mockito** e **Pitest** para testes de mutação.

### Estratégia de Testes
* **Testes Unitários:** Focámo-nos em testar a lógica central do jogo, incluindo o `Model` (Arena, Elementos, Estratégias), `Controller` (Ciclo de Jogo, Processamento de Input) e `View` (LanternaGUI, Viewers).
* **Mocking:** Utilizámos o `Mockito` para isolar dependências, permitindo-nos testar componentes como o `ArenaController` e a `LanternaGUI` sem depender do ecrã real ou de ficheiros externos.
* **Testes de Mutação:** Usámos o `Pitest` para avaliar a qualidade dos nossos testes. Ao introduzir falhas (mutantes) no código, verificámos se os nossos testes eram capazes de detetar erros de lógica, garantindo que a nossa elevada cobertura era significativa e não apenas "execução de linhas".

### 📊 Resultados dos Testes

#### Line Coverage (IntelliJ)
![Line Coverage Report](docs/img/coverage.png)

#### Mutation Coverage (Pitest)
![Mutation Coverage Report](docs/img/pitest_final.png)

### 📈 Evolução: Antes vs Depois

Realizámos uma fase extensiva de refatorização e testes para melhorar a nossa Cobertura de Mutação. Aqui está a comparação que mostra o impacto do nosso trabalho:

| Métrica | Estado Inicial | Estado Final | Melhoria |
| :--- | :---: | :---: | :---: |
| **Line Coverage** | 51% | **76%** | 📈 +25% |
| **Mutation Coverage** | 28% | **56%** | 🚀 +28% |
| **Test Strength** | 65% | **77%** | 💪 +12% |

### 🏆 Principais Conquistas
* **Pacote View (100% Mutation Coverage):** Testámos totalmente a lógica de renderização usando mocks para simular o comportamento da GUI.
* **Estratégias (RapidFire, Sniper, Simple):** Criámos testes dedicados para verificar o cálculo de dano, cooldowns e alcance, reduzindo significativamente os bugs no sistema de combate.
* **Arena & Economia:** Validámos o sistema de ondas (waves), o pathfinding dos inimigos e a economia de construção de torres (validação de dinheiro).
* **Lógica do Controlador:** Cobrimos casos extremos (edge cases), como tentar construir sem dinheiro ou fora das áreas permitidas.

### Relatório Visual (Pitest)
**Antes:**
![Initial Report](docs/img/pitest_initial.png)

**Depois:**
![Final Report](docs/img/pitest_final.png)

---

## SELF-EVALUATION

- Tiago Meireles: 33.3%
- Miguel Frias: 33.3%
- João Pereira: 33.3%