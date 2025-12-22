# Tower Defense - LDTS 2024

## Descrição do Jogo
Um jogo de Tower Defense desenvolvido em Java usando a biblioteca Lanterna.
O jogador controla um cursor para colocar torres estrategicamente e impedir os inimigos de chegar à base.

## Comandos de Jogo:

Setas do Teclado: Movimentar o Herói (X).

Tecla 1: Construir Torre Simples (T) — $50

Tecla 2: Construir Torre Rapid Fire (R) — $100

Tecla 3: Construir Torre Sniper (S) — $150

Tecla Q: Sair do jogo / Voltar ao Menu.

## Features Implementadas 
Arquitetura: MVC e Padrão State./
Navegação: Menu Principal com opções Start/Exit. /
Movimento: Cursor (Herói) com movimento livre sobre o cenário./
Construção: Substituição de elementos de cenário (Walls) por Torres mediante custo em moeda./
Economia: Saldo e custo das torres./
Combate: Torres aplicam dano aos inimigos próximos (distance <= 3)./
Limpeza: Inimigos com HP <=0 são removidos./
Input/Output: Níveis carregados a partir de ficheiros de texto (.txt).

## Screenshots (Mockups)
> *Nota: Capturas de ecrã do estado atual do jogo.*

![Menu Principal](docs/img/Menu_Principal.png)

![Gameplay](docs/img/Jogo.png)
