# LOTM Anchors

Addon para **Minecraft 1.21.1 / NeoForge**, integrado ao **LOTMCraft 1.13.3**.
Interface, mensagens e comentarios da configuracao em ingles.

Versao atual: **1.15.1**. Balanceamento configuravel.

Os itens proprios do addon aparecem na aba criativa **LOTM Anchors**: **Church Altar** e **Expedition Journal**. O LOTMCraft mantem suas proprias abas.

Melhorias futuras do altar: [lista de melhorias](docs/ROADMAP.md).

## Funcionalidades

- Ancoras persistentes e estabilidade para o avanco de Sequences, usando o sistema nativo de falha.
- Recompensas por quests, com protecao contra repeticao conforme configuracao.
- Fe integrada a oracao por nomes honorificos: o destinatario convida e o orador aceita ou recusa.
- Contribuicao dos fieis ponderada pela propria Sequence; ultima Sequence conhecida preservada offline.
- Fontes unicas de origem: Red Priest Team/NPCs, Error avatars, Fool marionettes e Visionary virtual personas.
- Painel `/anchors sources` com categorias nativas e fontes vinculadas, ordenacao por Sequence mais forte, paginacao e detalhes ao passar o mouse.
- Remocao de fieis com confirmacao; as entidades do mod principal sao somente de consulta.
- Historico persistente com os ultimos 32 eventos, em tela separada e sem avisos extras no chat.
- Pressao opcional sobre a sanidade nativa quando faltam ancoras, com tolerancias e avisos por estagio.
- Previa de requisitos, deficit, risco adicional e teto de sanidade da proxima Sequence.
- Perda offline opcional, proporcional ao percentual diario e ao tempo configurados.

As contribuicoes dinamicas sao recalculadas; nao sao creditadas permanentemente
no saldo de ancoras normais. Fontes descarregadas podem deixar de contribuir.

## Requisitos e build

- JDK 21.
- LOTMCraft **1.13.3 completo**, baixado separadamente.
- Internet no primeiro build para baixar Gradle, NeoForge e Minecraft.

```powershell
git clone https://github.com/KawanVillar/LOTM-Anchors.git
cd LOTM-Anchors
```

Coloque o mod em `libs/lotmcraft-1.13.3.jar`. Veja [libs/README.md](libs/README.md).
Nao basta um patch contendo somente recursos: `validateLotmDependency` verifica
se o arquivo contem `BeyonderData.class`.

```powershell
.\gradlew.bat build
```

No Linux/macOS, use `./gradlew build` com Java 21. O primeiro build pode demorar
para preparar o ambiente Minecraft. Os JARs ficam em `build/libs/`.
O arquivo de distribuicao desta versao e `lotm_anchors-1.15.1.jar`.

Instale o addon e o LOTMCraft na pasta `mods` do cliente e do servidor.
Cliente e servidor precisam da mesma versao do addon: **protocolo 15**.
Nao inclua `libs/`, caches, instancias de teste ou JARs gerados no commit.
O Gradle Wrapper, incluindo seu JAR, faz parte do repositorio.

## Comandos

| Comando | Funcao |
| --- | --- |
| `/anchors` | Resumo de estabilidade |
| `/anchors sources` | Fontes, vinculos e acesso a History |
| `/anchors info <player>` | Consultar outro jogador; operador nivel 2 |
| `/anchors give <player> <amount>` | Adicionar ancoras normais; operador nivel 2 |
| `/anchors take <player> <amount>` | Remover ancoras normais; operador nivel 2 |
| `/anchors set <player> <amount>` | Definir ancoras normais; operador nivel 2 |
| `/faith` | Consultar vinculos de fe |
| `/faith leave` | Encerrar o proprio vinculo como fiel |
| `/faith remove <UUID>` | Remover um dos seus fieis |

Convites e respostas usam os botoes enviados no chat apos a oracao nativa.
O vinculo so concede contribuicao apos consentimento; cada fiel tem um patrono.
A consulta de outro jogador e restrita a operadores. Remover fieis pelo painel
exige ser o proprio dono do vinculo, mesmo para operadores.

## Igrejas de jogadores

- Funde com `/church create <nome>` na Sequence 2, 1 ou 0, sem outro vinculo de fe. Cada jogador pode fundar uma igreja; nomes sao unicos.
- `/church` mostra altar, membros, cargos e contribuicao dos Villagers. A divindade da igreja tem acesso ao painel existente de fontes; Villagers aparecem em **NPCs**.
- `/church advanced invite <player>` envia convite com aceite/recusa. A adesao usa o mesmo vinculo de fe das oracoes nativas, sem duplicar ancoras. Fieis existentes passam a integrar a igreja do seu patrono.
- `/church advanced role <UUID> <pontiff|bishop|cleric|faithful>` atribui cargos, somente pela divindade da igreja. Ha no maximo um pontifice. Pontifice e clerigos podem convidar/remover fieis e colocar o altar; somente a divindade da igreja pode remover lideres ou alterar cargos.
- `/church advanced remove <UUID>` encerra a filiacao e o vinculo de fe. `/church advanced leave` equivale a `/faith leave`; cargos sao revogados ao sair ou ser removido. A divindade da igreja nao pode aderir a outra fe.
- A igreja e seus cargos persistem offline e apos regressao de Sequence. A contribuicao dos jogadores mantem as regras de elegibilidade do sistema de fe.

### Altar e Villagers

Fabrique um **Church Altar**: uma barra de ouro acima de um livro, dois tijolos de pedra nas laterais do livro e tres tijolos de pedra na base (cinco no total). Coloque com a divindade da igreja, pontifice ou clerigo. Cada igreja tem um altar; remova o anterior antes de mudar o local. O altar nao pode ser movido por pistoes. Nao exige uma construcao especifica ao redor.

Padroes configuraveis em `[church]`: raio esferico de **32 blocos**, **300 segundos** para afiliacao, **5 ancoras** por Villager e limite de **100 contribuindo simultaneamente**. A verificacao acontece a cada 5 segundos; o tempo inicial pode variar em ate um intervalo. Apenas Villagers adultos, vivos e sem controle nativo de subordinado/marionete podem ser afiliados. O tempo precisa ser continuo nas observacoes; sair da area ou uma lacuna de carregamento reinicia o progresso. Nao ha progresso offline.

Cada Villager guarda uma unica afiliacao nos seus dados persistentes. Em sobreposicoes, o UUID da divindade da igreja define uma prioridade estavel; nao ha troca de igreja automatica. A afiliacao continua ao sair da area, descarregar ou perder o altar. Somente Villagers carregados, vivos, adultos e dentro da area do altar ativo contribuem. Controles nativos excluem a contribuicao religiosa, evitando duplicacao de corpos mesmo entre patronos diferentes.

Quebrar o altar desativa a area e preserva a igreja e as afiliacoes. Reconstruir permite retomar as contribuicoes. Nenhum chunk e forcado a carregar. Como vinculos de fe, a contribuicao religiosa pode chegar aa divindade da igreja em outra dimensao, desde que o altar e os Villagers estejam carregados; fontes nativas continuam com a restricao de dimensao existente. A divindade da igreja precisa estar vivo, ser Beyonder e nao estar como espectador para receber a contribuicao dos Villagers.

A administracao da igreja possui menu ao clicar no altar e comandos; a lista grafica de fontes continua sendo `/anchors sources`. O autor confirmou no jogo a afiliacao e contribuicao de Villagers, perda/retorno das ancoras ao remover/recolocar o altar, bloqueio de segundo altar e de duplicacao. Reinicio e testes multiplayer de convites/cargos continuam pendentes. O novo modelo visual da versao 1.2.0 ainda precisa de verificacao no jogo.

## Crescimento da igreja e desenvolvimento do NPC

A igreja inicia no nivel 1. A reserva passiva cresce somente enquanto o altar esta carregado e ativo: **50 pontos por nivel a cada 30 segundos** por padrao. Ela entra nas fontes/estabilidade, sem credito permanente no saldo normal. Quebrar ou descarregar o altar suspende sua contribuicao e crescimento, mas preserva a reserva. Recolocar nao concede bonus nem reinicia temporizadores.

| Nivel | Teto da reserva passiva | Capacidade de fieis |
| --- | --- | --- |
| 1 | 5000 | 8 |
| 2 | 10000 | 16 |
| 3 | 15000 | 24 |
| 4 | 20000 | 32 |
| 5 | 25000 | 40 |

No nivel 5, a reserva de 25.000 cobre cerca de 83% das 30.000 ancoras exigidas para Sequence 0. Ancoras normais conquistadas nas Sequences 9-3 continuam somando, assim como fieis e outras fontes elegiveis. O ganho aumenta com o nivel (50/100/150/200/250 por intervalo); preencher do zero leva 50 minutos carregados.

Valores ajustaveis em `[church_growth]`: `faith_cap_per_level=5000` e `faith_gain_per_level=50`. A nova chave de teto substitui `base_faith_cap`, inclusive em mundos existentes; a reserva salva nao e preenchida nem apagada pela atualizacao. A capacidade tambem respeita `[church] contributing_villager_limit`. Vinculos antigos nao sao apagados, mas a contribuicao dos Villagers passa a respeitar a capacidade do nivel. A reserva passiva, a fe de missoes e os demais tipos de ancoras sao fontes separadas, com seus respectivos limites.

A cada **120 segundos carregados**, o altar tenta trazer um Villager adulto ja afiliado, em uma posicao livre, proxima e sobre chao solido. Ele tem profissao, reproducao e comercio normais. O nome **Faithful of <igreja>** permite reconhecimento ao olhar para ele; nomes personalizados existentes sao preservados. A conversao de Villagers trazidos pelo jogador continua funcionando.

Fieis gerados continuam ocupando capacidade ao sair da regiao ou descarregar. Fieis locais ja existentes tambem impedem novas chegadas quando a regiao esta cheia. Mortes liberam a vaga e reiniciam o intervalo, sem reposicao instantanea. Nao ha carregamento forcado, crescimento offline nem chegadas acumuladas durante ausencia.

### Projetos e aprovacao de nivel

Na aba **Growth**, membros podem doar da mao principal apenas o que falta para o projeto: **16 x nivel atual Pounds no tesouro e 4 x nivel ingredientes Beyonder**. Sao aceitos ingredientes nativos de pocao e caracteristicas Beyonder do LOTMCraft como suprimentos Beyonder; outros itens ou livros renomeados nao contam. Os materiais ficam guardados no projeto e nao concedem ancoras ou contribuicao automaticamente.

Para os niveis 2/3/4/5 sao exigidas **5/15/30/50 missoes concluidas acumuladas**, respectivamente. Apenas a divindade da igreja aprova quando tudo estiver pronto; aprovar consome os materiais do projeto e aumenta os limites, sem preencher instantaneamente a reserva. Contagem de missoes de expansao comeca nesta versao, sem estimativa retroativa do historico antigo. Comandos equivalentes: `/church advanced growth donate` e `/church advanced growth approve`.

### Desenvolvimento do Missionario

O NPC recebe **10 pontos proprios de contribuicao** ao atender uma entrega de missao concluida, vivo e carregado, proximo ao jogador. Pontos disponiveis e contribuicao historica sao separados. Nao recebe pontos por ficar parado, por doacoes de materiais ou por repetir um callback de recompensa.

Na aba **NPC**, solicite o proximo avanco. Basta conhecer a formula exata na biblioteca e fornecer a **caracteristica Beyonder nativa da proxima Sequence**, do mesmo pathway. Nao exige nem gasta contribuicao. O nivel da igreja limita o proximo avanco: niveis 1/2/3/4/5 permitem Sequences 5/4/3/3/2. Nao ha salto de Sequence nem troca de pathway. NPCs ja mais fortes nao regridem.

A divindade da igreja ou uma autoridade de cargo superior ao NPC, com Sequence igual ou mais forte que o alvo, aprova usando a caracteristica exata no Vault ou na mao principal. A formula permanece conhecida; nao e necessario retirar sua copia fisica. **O avanco aplica diretamente a nova Sequence pela API nativa do LOTMCraft, sem animacao de pocao, levitacao ou dano agendado.** Uma caracteristica e consumida apos confirmar a mudanca. Pontos de contribuicao sao preservados.

Tentativas antigas interrompidas sao encerradas e o NPC e recolocado em solo seguro quando carregado. O servo principal permanece no pathway da divindade; aliados seguem o caminho com que foram contratados. O painel **Expeditions > Roster** permite pedir/aprovar o avanco do NPC selecionado. Comandos do servo principal continuam sendo `/church advanced npc request`, `approve` e `reject`.

### Titulos da divindade

O titulo visivel substitui "Patron": **Subsidiary God** para Sequences 2 e 1; **King of Angels** apenas na Sequence 1 com pelo menos **uma caracteristica extra de Sequence 1 absorvida OU uma Uniqueness possuida**; **True Deity** na Sequence 0. Caracteristicas de outras Sequences, itens no inventario e estoque do Vault nao contam. A consulta usa o contador nativo de extras da Sequence 1 e a posse nativa de Uniqueness. O ultimo titulo validado e preservado offline.

### Percepcao de afiliacao

A afiliacao aparece no HUD durante leituras autorizadas de **Spectating, Decryption, Eye of Death, Spirit Vision, Discernment, Weakness Detection, Luck Perception, Dimension Sight e Eye of Order**. A integracao segue os alvos aprovados pelas habilidades nativas, incluindo habilidades compartilhadas, sem liberar caminhos ou Sequences bloqueados. Leituras de area mostram o alvo olhado, dentro do conjunto autorizado e com linha de visao. Os dados expiram rapidamente ao encerrar a leitura. Inclui Villagers afiliados, membros de fe e Missionario.

As regras, persistencia e permissoes possuem testes automatizados. Nascimento dos Villagers, comercio, leitura de afiliacao e o fluxo completo de avanco nativo do NPC precisam de validacao no jogo.

## Vault de caracteristicas

A aba **Vault** do altar guarda caracteristicas nativas das Sequences **9 a 1**, organizadas por pathway em ordem alfabetica e por Sequence. O limite conta **unidades totais**, compartilhadas por todos os tipos: **64 / 128 / 192 / 256 / 320** nos niveis 1-5. Ajustavel em `[church_growth] vault_characteristics_per_level`.

A aba **Vault** abre uma grade de armazenamento com icones, organizada por **Sequence 9 a 1** e uma aba **All**. O seletor superior alterna entre **Characteristics** e **Ingredients**, preservando os dois estoques e seus limites separados.

- **Deposit Sequence N** transfere do inventario principal e da barra rapida todos os itens do tipo e da Sequence selecionados, ate o limite disponivel.
- Na aba **All**, **Deposit all Seqs** organiza todos os itens elegiveis nas respectivas Sequences.
- **Deposit held** guarda o item da mao principal; nas telas maiores tambem e possivel clicar no inventario exibido para depositar. Clique direito transfere uma unidade.
- Clique esquerdo em um item guardado retira ate uma pilha nativa; clique direito retira uma unidade. Retirada exige lideranca e espaco disponivel, aproveitando pilhas compativeis existentes.

O restante que nao couber permanece no inventario. Armadura, mao secundaria, formulas e itens de outro tipo nao entram no deposito em lote. Os servidores validam igreja, distancia do altar/NPC registrado, cargo, slot real e tipo/Sequence nativos; os dados do cliente nao definem a quantidade ou a identidade do item.

As quantidades ampliadas continuam virtuais no estoque; a retirada respeita o tamanho nativo da pilha. Variantes de componentes preservam entradas e UUIDs separados, com identificador visivel na dica. A grade se adapta a escala do GUI; o inventario do jogador aparece nas telas com altura suficiente. O estoque anterior e reutilizado sem migracao nem perda.

Caracteristicas identicas se acumulam no Vault mesmo que o item nativo nao empilhe no inventario. Dados/componentes diferentes ficam em grupos separados; nomes e demais componentes sao preservados ao retirar. O limite de empilhamento do inventario continua nativo. Existem ate 1.024 variantes por igreja para limitar os pacotes.

A aprovacao de avanco do NPC busca primeiro a caracteristica exata no Vault; se nao houver, usa a da mao principal. Consome uma unidade somente ao iniciar uma tentativa aceita; cancelamento ou recusa devolve a reserva ao Vault. Conhecimento da formula e pontos de contribuicao sao mantidos.

O estoque e salvo na igreja e preservado ao quebrar/recolocar o altar. Igrejas existentes iniciam com Vault vazio. Reduzir a capacidade na configuracao nao apaga o que ja estava guardado: bloqueia novos depositos ate abrir espaco. Persistencia dos ItemStacks/componentes e interacoes completas ainda precisam de validacao dentro do jogo; os testes sem Minecraft cobrem contagem, capacidade, variantes, rollback e pacotes.

## Expedicoes e aliados

Interagir com um NPC da propria igreja abre diretamente o **GUI**, sem mural de missoes no chat. Abra **NPC > Expeditions** para acessar **Roster**, **Ingredients** e **Recruit**. O acesso exige estar a ate seis blocos do altar ativo ou de um NPC registrado dentro da area da igreja.

Na aba **Roster**, selecione o servo principal ou um aliado e use **Send**. Por padrao a expedicao custa **4 Pounds** e dura **300 segundos de simulacao do servidor**. O NPC desaparece durante esse periodo e retorna com o mesmo UUID, aparencia, nome, caminho e Sequence. Nao exige navegar pela regiao nem carrega chunks a forca.

A recompensa tem **3 sorteios**, cada um de **3-6 unidades** de ingredientes nativos do caminho do NPC (incluindo ingredientes universais): **75% mesma Sequence, 15% uma mais fraca (numero +1), 10% uma mais forte (numero -1)**. O limite 1-9 e respeitado. Se uma faixa nao possui ingredientes registrados para aquele caminho, usa a faixa da propria Sequence. A recompensa e sorteada na partida e salva, sem novo sorteio ao reiniciar.

O tempo progride enquanto o servidor simula, inclusive quando a igreja esta descarregada; nao usa tempo de relogio offline. O retorno espera o altar ativo/carregado e espaco livre em chao solido proximo. O NPC recebe **10 pontos de contribuicao** uma vez ao retornar. Os itens entram no deposito; se estiver cheio, a recompensa restante fica pendente e bloqueia nova partida ate ser guardada. Morte/controlador invalido de um NPC presente impede o envio; NPC descarregado nao e substituido.

A aba **Recruit** contrata aliados de caminhos cuja **formula nativa de Sequence 9** esteja conhecida na biblioteca. Comecam na Sequence 9, custam o mesmo recrutamento do Missionario (**16 Pounds**) e podem evoluir pela mesma regra de formula, caracteristica e aprovacao ate o limite do nivel da igreja (5/4/3/3/2). O limite de aliados e **2 por nivel** (2-10); nao inclui o servo principal. Reduzir o limite na configuracao nao apaga aliados existentes. O servo principal continua obrigatoriamente no caminho da divindade; aliados podem ser de outros caminhos.

Aliados presentes passeiam por posicoes acessiveis perto do altar, preservando o registro ao descarregar. Nao ficam presos ao posto do Missionario nem iniciam combate autonomo enquanto passeiam. A morte libera sua vaga. Todos os NPCs da igreja mantem supressao de drops/XP/trades para evitar duplicacao dos recursos pagos.

A aba **Ingredients** abre a mesma grade por Sequence do Vault, selecionando o deposito de ingredientes. Ele continua separado das caracteristicas e guarda **256 unidades por nivel** (256-1.280). Membros podem depositar por clique ou em lote; lideres retiram pilhas nativas, com componentes personalizados preservados.

Configuracoes em `[church_growth]`: `allies_per_level`, `expedition_seconds`, `expedition_pound_cost`, `expedition_reward_rolls` e `ingredient_storage_per_level`. A coleta fisica local de 1.9.0 foi desativada; ordens antigas sao encerradas sem apagar o deposito. Missoes de jogadores continuam disponiveis pela aba Missions e seus dialogs nativos.

Regras de recompensa, persistencia de partida/retorno pendente, titulos, registro de rede e uso do avanco direto possuem testes automatizados. Desaparecimento/retorno do corpo, passeio, acesso pelo NPC e fluxo completo de evolucao ainda precisam de validacao no jogo.

## Limites de trafego dos GUIs

Os tres tipos de pedido cliente-servidor do addon (altar, fontes e historico) passam por um limite **antes de entrar na fila principal**: capacidade inicial de oito pedidos, reposicao de oito por segundo por conexao e **no maximo duas tarefas pendentes**. A verificacao na thread de rede usa apenas identidade da conexao e tempo monotono; inventarios, igrejas, permissoes e mundo continuam acessados na thread principal. Conexoes encerradas nao executam alteracoes pendentes.

Os limites especificos permanecem: acoes do altar a cada cinco ticks e consultas de fontes/historico a cada dez. A remocao de fieis tambem respeita o limite, sem desvio para forcar novas varreduras. Aberturas diretas por bloco, livro ou comando possuem limites de resposta.

A grade consulta atualizacoes a cada dois segundos, mas o servidor nao reconstrói nem reenvia o estoque quando sua revisao, capacidade, cargo e contexto nao mudaram. Abertura e troca explicita de deposito recebem o estado necessario; respostas antigas do tipo anterior sao ignoradas. Transferencias bem-sucedidas alteram a revisao e atualizam a tela. O painel de expedicoes nao reenvia o catalogo de ingredientes que a grade agora consulta separadamente. Leituras de afiliacao suprimem repeticoes, com atualizacao periodica para manter o HUD valido.

Os testes sinteticos cobrem rajadas, fila pendente, troca de estado e tamanho do pacote. Com 1.024 variantes e rotulos UTF-8 no tamanho maximo, a grade serializou **942.126 bytes**, abaixo do limite clientbound nativo de 1 MiB; entradas normais sao menores. Isso valida os limites do addon, mas nao substitui medicao de TPS, latencia e trafego em um servidor multiplayer real. Pacotes do proprio LOTMCraft e do Minecraft mantem seus mecanismos nativos.

## Livro de Expedições

Fabrique o **Livro de Expedições / Expedition Journal** em uma bancada, usando esta receita:

| Pena | Bussola | Bolsa de tinta |
| --- | --- | --- |
| Couro | Livro | Couro |
| Papel | Pepita de ouro | Papel |

O livro possui modelo 3D proprio, com capa azul, lombada de couro, paginas claras, detalhes dourados e rosa dos ventos. Identificador: `lotm_anchors:expedition_journal`. Clique com o botao direito para ler os registros da sua igreja em qualquer lugar. Tambem esta disponivel em **NPC > Expeditions > Roster > Journal**.

Guarda os **20 retornos mais recentes**, com nome do NPC, caminho, Sequence, dia de servidor, ingredientes e quantidades totais. Ingredientes repetidos no mesmo retorno aparecem somados. Uma mensagem de conclusao tambem e enviada aos membros online. O registro captura a recompensa inteira antes da transferencia ao deposito, inclusive itens pendentes por falta de espaco; consultar ou copiar o livro nao concede itens extras. O livro consulta a igreja atual do leitor, sem expor registros de outras igrejas.

O historico comeca com os proximos retornos, sem reconstruir missoes anteriores. Novas partidas passam a conceder **3-6 unidades por sorteio** (9-18 no padrao de tres sorteios); partidas ja em andamento preservam os itens sorteados anteriormente. Ingredientes compartilhados aceitam listas nativas separadas por virgula e participacao em receitas do caminho, corrigindo a falta de recompensas do Justiciar.

## Missoes exclusivas por caminho

Cada igreja oferece **uma missao tematica do caminho da sua divindade**, seguida pelas dez missoes comuns. Todos os fieis podem realiza-la independentemente do proprio caminho. A restricao e validada no servidor no aceite, inclusive quando solicitado fora do GUI. O caminho validado e salvo para continuar oferecendo a missao com a divindade offline; igrejas antigas podem recuperar o caminho pelo servo principal registrado ou quando a divindade entrar.

| Caminho | Objetivo exclusivo |
| --- | --- |
| Abyss | Derrotar 16 creepers |
| Black Emperor | Entregar 16 barras de ouro |
| Chained | Derrotar 12 aranhas da caverna |
| Darkness | Derrotar 8 endermen |
| Death | Derrotar 16 esqueletos |
| Demoness | Entregar 24 olhos de aranha |
| Door | Entregar 8 pérolas de ender |
| Error | Entregar 4 relógios |
| Fool | Entregar 4 pés de coelho |
| Hanged Man | Derrotar 6 bruxas |
| Hermit | Entregar 32 lápis-lazúlis |
| Justiciar | Derrotar 8 saqueadores na área do altar original |
| Moon | Entregar 4 lágrimas de ghast |
| Mother | Entregar 24 abóboras |
| Paragon | Entregar 32 redstones |
| Red Priest | Derrotar 12 saqueadores |
| Sun | Derrotar 16 zumbis |
| Twilight Giant | Derrotar 12 zumbis na área do altar original |
| Tyrant | Derrotar 12 afogados |
| Visionary | Entregar 24 fragmentos de ametista |
| Wheel of Fortune | Entregar 12 esmeraldas |
| White Tower | Entregar 8 livros |

As recompensas sao **4-5 Pounds**, contribuicao pessoal e fe temporaria limitada. Coletas consomem os itens na entrega; cacas conferem o tipo exato da criatura e nao contam marionetes, subordinados ou criaturas marcadas como VoidSummoned. Objetivos locais exigem a area do altar original. Entrega exige o vinculo com a igreja e o altar de origem. Mantem uma quest nativa ativa, o limite diario e o cooldown de repeticao. Trocar o caminho da divindade muda novas ofertas; contratos ja aceitos continuam ligados a igreja original.

## Ancoras dos servos Beyonders

O Missionario principal e os aliados registrados contribuem como fontes em **/anchors sources > NPCs**. A divindade precisa estar viva, ser Beyonder e nao estar como espectador. O altar deve estar carregado/ativo e o NPC presente, vivo, carregado, dentro da area e sem controle de marionete/subordinado.

| Sequence do NPC | Ancoras padrao |
| --- | --- |
| 9 | 10 |
| 8 | 15 |
| 7 | 25 |
| 6 | 35 |
| 5 | 50 |
| 4 | 100 |

Valores separados e configuraveis em `[church_servants]`, com ativacao e tabela das Sequences 0-9 para compatibilidade com NPCs administrados por comandos. A progressao normal agora acompanha o nivel da igreja, ate Sequence 2 no nivel 5. O valor segue a Sequence real do corpo, nao o ultimo valor de uma copia salva. Saida em expedicao, descarregamento, morte, controle externo e perda do altar suspendem a contribuicao. Um corpo nao duplica valor com as fontes nativas de controle. Os servos nao ocupam as vagas de Villagers; respeitam o limite proprio de aliados.

O altar continua acumulando **50 pontos por nivel a cada 30 segundos carregados**, com teto de 5.000 por nivel, e tentando trazer um **Villager fiel a cada 120 segundos**, respeitando capacidade, chao e espaco livre. A busca de chegada prefere o nivel do altar, permitindo igrejas cobertas sem usar o telhado como altura de nascimento. As reservas, o cadastro de fieis e o progresso persistem. Nao ha carregamento forcado de chunks nem acumulacao retroativa durante ausencia.

## Menu do altar

Clique com o botao direito no altar da sua igreja para abrir uma tela com abas **Church**, **Missions**, **Library**, **Clergy**, **Growth**, **NPC** e **Vault**. E necessario estar a ate 6 blocos do altar ativo. Clicar no altar de outra igreja nao abre o seu menu. Agachar e clicar continua mostrando a identificacao no chat.

- **Church:** divindade e titulo, contribuicao, saldo de Pounds, estado do Missionario, campo de nome, recrutamento com confirmacao e reposicionamento.
- **Missions:** consultar e aceitar na tela nativa, entregar, abandonar com confirmacao e ativar/desativar modelos conforme o cargo.
- **Library:** ver ingredientes na tela nativa, depositar a formula da mao principal com confirmacao e retirar copias disponiveis. Retirada continua restrita a lideranca.
- **Clergy:** listar/selecionar fieis, convidar um jogador online pelo nome, atribuir cargos e remover com confirmacao. Somente a divindade da igreja atribui cargos; a verificacao de permissao e repetida no servidor.

A biblioteca mostra ate tres formulas por vez, com linhas compactas em escalas de GUI maiores, e tem uma pagina por pathway, em ordem alfabetica; as formulas daquele caminho aparecem da Sequence 9 ate a 1. Use a roda do mouse ou os botoes ^/v para rolar as Sequences, sem criar paginas extras. As setas </> trocam o caminho. Ao atualizar ou depositar outro caminho, o caminho selecionado e preservado. As demais listas sao paginadas. **Refresh** atualiza os dados sem perder a aba, a pagina e os campos de texto; **Close** fecha. A tela de ingredientes e a tela de aceite continuam sendo as do LOTMCraft; para retornar, feche-as e clique no altar. Todos os comandos anteriores continuam disponiveis.

O recrutamento usa exclusivamente itens nativos **One Pound**, sem conversao automatica de Soli e sem cobrar esmeraldas. O preco fica em `[church_missions] missionary_pound_cost`, padrao 16. O antigo campo `missionary_emerald_cost` deixou de controlar o recrutamento; servidores com preco personalizado precisam configurar o novo campo em Pounds. As missoes da igreja tambem pagam Pounds; os valores por tarefa estao na tabela abaixo.

## Biblioteca de formulas da igreja

Cada igreja possui conhecimento persistente por **pathway e Sequence exatos (9 a 1)**. Nao existem formulas de Sequence 0 na biblioteca. As formulas sao os itens nativos de receita de pocao do LOTMCraft (`PotionRecipeItem`); o servidor confere sua identidade no catalogo nativo. Renomear papel/livros, segurar uma pocao pronta ou enviar nomes de caminho pelo cliente nao ensina formulas.

- `/church advanced library` abre a lista no chat, com uma pagina por pathway em ordem alfabetica e todas as suas formulas da Sequence 9 a 1 e acesso pelo mural do altar ou por `/church`.
- `/church advanced library <pagina>` navega entre os caminhos depositados.
- `/church advanced library deposit` deposita a formula da **mao principal**. Cada deposito transfere uma copia para o cofre, inclusive no Criativo. Repeticoes acrescentam copias fisicas ao estoque; estoque cheio recusa sem consumir itens. Qualquer membro confirmado, incluindo o fundador solo, pode doar perto do altar ativo da propria igreja (ate 6 blocos).
- `/church advanced library view <pathway> <sequence>` abre a tela nativa de ingredientes de uma formula ja conhecida. A lista oferece botoes para isso. A tela e de consulta e nao fornece ingredientes.
- `/church advanced library withdraw <pathway> <sequence>` retira uma copia nativa do cofre. Somente a divindade, pontifice, bispo ou clerigo, a ate 6 blocos do altar ativo. Precisa de uma copia disponivel e um slot vazio no inventario; retirar nao apaga o conhecimento. Os botoes **Withdraw 1** aparecem para lideres na biblioteca.

O conhecimento e permanente e coletivo daquela igreja: continua apos reiniciar, quebrar/recolocar o altar ou o doador sair. Nao ha recompensa de ancoras/contribuicao por deposito ou retirada. O caldeirao nativo exige uma formula fisica no slot de receita: retire uma copia, prepare a pocao com seus ingredientes e devolva a formula com `/church advanced library deposit`. Conhecimento sem estoque nao gera copias. O cofre armazena o tipo nativo da formula e a quantidade; nomes e componentes personalizados da copia nao sao preservados. Formula de Sequence 4 nao desbloqueia automaticamente as Sequences 9 a 5.

**Novos recrutamentos do servo principal exigem a formula de Sequence 9 do pathway da divindade da igreja.** Ele continua nascendo no mesmo pathway da divindade da igreja; nao e possivel escolher outro apenas por conhecer sua formula. O bloqueio acontece antes de gastar Pounds. NPCs existentes sao preservados; atualizar nao cria conhecimento gratuito na biblioteca. Se o NPC morrer, seu novo recrutamento exige a formula.

Ao atualizar da 1.3.0, cada formula conhecida recupera no estoque a unica copia consumida naquela versao. A migracao e persistida na primeira alteracao/salvamento e uma retirada nao e recuperada novamente ao reiniciar.

A biblioteca ja pode guardar formulas de outras Sequences/caminhos como base para as proximas etapas. Progressao do Missionario por contribuicao e aprovacao ja esta disponivel na aba NPC. Auxiliares de outros pathways e servicos de habilidades continuam para etapas futuras. Receitas depositadas nao promovem NPCs automaticamente.

## Missoes da igreja e LOTMCraft

| Objetivo | Quantidade | Pounds |
| --- | --- | --- |
| Monstros hostis | 12 | 3 |
| Nether Wart | 16 | 3 |
| Monstros dentro da area do altar | 8 | 4 |
| Zumbis | 16 | 4 |
| Esqueletos | 12 | 4 |
| Aranhas | 12 | 4 |
| Polvora | 24 | 5 |
| Po de glowstone | 16 | 4 |
| Papel | 32 | 3 |
| Trigo | 48 | 3 |

As coletas conferem e consomem o item especifico na entrega. As cacas especializadas exigem o tipo exato de monstro, nao suas variantes. O padrao continua sendo 3 conclusoes por dia de simulacao; `daily_limit` pode ser ajustado de 0 a 100, sem alterar o intervalo de repeticao de cada modelo.


As 32 tarefas (dez comuns e 22 de caminhos) sao subclasses reais de `Quest`, registradas no `QuestRegistry` do LOTMCraft. O aceite usa a tela nativa; progresso, historico de conclusao, abandono, recompensas de itens e eventual bonus nativo de mapa usam o `QuestManager`. A restricao nativa de uma quest ativa vale tambem para missoes comuns do LOTMCraft.

- `/church advanced missions` abre o mural no chat, com botoes para a tela nativa. Clicar no altar tambem abre o mural; agachar e clicar continua mostrando a identificacao do altar.
- `/church advanced missions offer <quest>`: tarefas `church_hunt` (12 monstros hostis), `church_ingredients` (entregar 16 Nether Wart) e `church_purification` (8 monstros hostis dentro do raio do altar original). Purificacao elimina ameacas; nao modifica blocos nem biomas. Entidades controladas como marionetes/subordinados e criaturas marcadas como VoidSummoned nao contam.
- `/church advanced missions deliver`: retorne a ate 6 blocos do altar original ou do Missionario registrado, dentro da area ativa. O progresso para em 99% ate a entrega; na coleta, os ingredientes sao conferidos novamente e consumidos do inventario principal. A recompensa nativa e de 3 a 5 Pounds, conforme a missao, sem digestao extra. Missoes ja aceitas em versoes anteriores passam a pagar Pounds na entrega. Recompensas nativas podem incluir o bonus aleatorio de mapa do proprio LOTMCraft.
- `/church advanced missions discard` abandona sem recompensa. O abandono nativo tambem encerra o contrato. Trocar de igreja nao transfere o progresso para outra divindade da igreja. Se o altar mudar de local, abandone a tarefa e aceite novamente; recolocar no mesmo local preserva o contrato.
- Lideres podem usar `/church advanced missions enable <quest>` e `disable <quest>` junto ao altar. Divindade, pontifice, bispo e clerigo administram o mural. Desativar um modelo impede novos aceites, preservando os contratos existentes. Objetivos/recompensas arbitrarios e deposito de recompensas manuais ainda nao fazem parte desta versao.

O fundador pode aceitar e concluir as mesmas tarefas no solo, recebendo itens, contribuicao e fe temporaria para sua propria igreja. Padroes em `[church_missions]`: ate 3 conclusoes por jogador por 24000 ticks do servidor, intervalo de 24000 ticks para repetir o mesmo modelo, 10 pontos de contribuicao pessoal e 20 ancoras temporarias para a divindade da igreja por conclusao. Fe de missoes dura 1200 segundos de simulacao, com teto de 200 por igreja; excesso nao e guardado. Dormir ou alterar o horario do mundo nao reinicia limites. Servidor desligado nao avanca esses tempos.

A contribuicao e reputacao persistente daquele jogador naquela igreja, separada das ancoras. A fe temporaria aparece como **Church mission faith** na aba **NPCs**, em uma linha agregada identificada como nao sendo um NPC fisico. Ela participa do total, da estabilidade, do risco e da sanidade sem credito permanente nem duplicacao da recompensa antiga de quests. A divindade da igreja pode estar offline na conclusao; o credito fica salvo e pode expirar enquanto o servidor continua rodando.

### NPC Missionario

Use `/church advanced missions recruit <nome>` com um lider proximo ao altar. Custa 16 Pounds nativos (`lotmcraft:one_pound`) por padrao e requer a divindade da igreja online como Beyonder, alem da formula de Sequence 9 de seu pathway depositada na biblioteca. Deixe um espaco de dois blocos de altura sobre chao solido, dois blocos a esquerda de quem olha de frente para o altar. O NPC acompanha a orientacao do altar; se esse lado estiver bloqueado, nao aparece em outro lado. Use `/church advanced missions reposition` para mover gratuitamente o Missionario ja existente ao novo posto, desde que esteja carregado na mesma dimensao.

O Missionario e um `BeyonderNPCEntity` nativo, **Sequence 9 no pathway da divindade da igreja**, com nome proprio e registro persistente. Um por igreja; descarregar o NPC nao libera outro recrutamento. Sua morte libera a vaga. Ele permanece no posto, nao oferece comercio nem drops/XP e contribui como servo Beyonder enquanto estiver presente na area do altar ativo, conforme sua Sequence. Interagir abre diretamente o GUI. Ao se tornar marionete/subordinado, perde a autoridade de missao.

A primeira versao oferece o cargo de Missionario. O Missionario pode solicitar avanco de uma Sequence por vez ate o limite do nivel da igreja, com maximo de Sequence 2. Combate ativo e outros NPCs de clero continuam para etapas futuras. `bishop` nesta versao e um cargo administrativo de jogador, sem alterar sua Sequence.

Registro nativo e persistencia/limites possuem testes automatizados. A tela nativa de aceite, entregas, reinicio com quest ativa e o NPC ainda precisam de teste dentro do jogo, inclusive no solo, antes de considerar esta integracao validada.

## Configuracao

O arquivo SERVER fica em `<world>/serverconfig/lotm_anchors-server.toml`.
Use `defaultconfigs/` para definir valores iniciais de mundos novos.
Nao e necessario apagar configuracoes existentes para atualizar.

[examples/lotm_anchors-server.toml](examples/lotm_anchors-server.toml) e um exemplo
gerado pela propria definicao NeoForge. As regras sao globais por mundo/servidor;
valores de fontes especiais podem ser ajustados por categoria e Sequence.

| Secao | Conteudo |
| --- | --- |
| `[anchors]` | Requisitos de estabilidade, risco e convites |
| `[follower_values]` | Contribuicao por Sequence dos fieis |
| `[unique_anchors]` e subsecoes | Avatares, marionetes, personas e subordinados |
| `[quests]` | Recompensas e regras de quests |
| `[offline_decay]` | Perda offline opcional |
| `[anchor_sanity]` e `[anchor_sanity.max_penalty]` | Sanidade, tolerancias e penalidades |

### Sanidade

Desativada por padrao. Para ativar, altere no TOML do mundo e reinicie:

```toml
[anchor_sanity]
enabled = true
```

Nas Sequences 3 a 0, o deficit proporcional reduz gradualmente o teto de sanidade.
Com zero ancoras, os tetos padrao sao 85%, 70%, 50% e 35% do maximo nativo,
respectivamente. Metade das ancoras exigidas aplica metade da penalidade.

O requisito e o da **Sequence atual**. O addon nao cura nem reduz sanidade que ja
esteja abaixo do teto; o mod principal continua podendo aplicar seus proprios efeitos.
A reducao usa o setter sincronizado nativo como limite estrutural, sem reaplicar
os multiplicadores de dano de sanidade. Recuperar ancoras libera a restricao,
mas a recuperacao de sanidade continua a cargo do mod principal.

Padroes: checagem a cada 5 segundos, tolerancia inicial de 120 segundos apos
entrada/respawn/mudanca de Sequence e mais 30 segundos de deficit continuo.
Tempos usam a simulacao do servidor; nao ha pressao offline. Criativo e espectador
ficam isentos. `announce_pressure` controla os avisos por estagio.
A previa de avanco usa as fontes e o maximo nativo atuais; ambos podem mudar apos avancar.

### Historico

O botao **History** abre os ultimos 32 eventos, mais recentes primeiro.
Registra aceite/encerramento de vinculos, mudancas de contribuicao por Sequence
dos fieis e alteracoes observadas nos totais das categorias de fontes unicas.

Fontes unicas sao observadas a cada 5 segundos; o novo total precisa persistir
por 30 segundos. O primeiro levantamento apos entrada/respawn/reinicio e silencioso.
O historico nao atribui causas como morte ou exclusao a uma entidade que deixou
de contribuir. Nao recupera eventos anteriores a instalacao desta versao.
Os horarios usam o fuso do cliente. **Back to sources** retorna localmente,
preservando a aba e a pagina; **Refresh** busca dados atuais do servidor.

## Regras das fontes unicas e habilidades emprestadas

- **Red Priest:** Team de jogadores online e vivos, com vinculos nativos reciprocos
  e limite de membros respeitado. NPCs usam a subordinacao nativa e precisam estar
  carregados e vivos. Regressao para Sequence 4 preserva a contribuicao de NPCs
  com vinculo valido; o dono precisa continuar Red Priest.
- **Error:** avatares carregados com dono original confirmado.
- **Fool:** marionetes carregadas com controlador nativo confirmado.
- **Visionary:** personas mentais em hospedeiros online e avatares registrados.
  Avatares registrados indisponiveis aparecem sem contribuir; vinculos mentais
  usam a Sequence da Persona, nao a do hospedeiro.

Fontes com dono/controlador nativo valido podem contribuir mesmo quando o jogador
usa outro caminho. Isso inclui marionetes criadas com Puppeteering registrado,
replicado, roubado, compartilhado ou por artefato, e fontes efetivamente criadas
durante a imersao em um papel do Visionary. O addon nao desbloqueia habilidades:
Avatar Creation e Virtual Persona continuam com suas restricoes nativas.

As abas extras aparecem apenas quando existem fontes registradas/vinculadas;
as categorias nativas continuam disponiveis mesmo vazias. Mais de tres abas usam
duas linhas. Team continua restrito a lideranca nativa elegivel de Red Priest.

Cada corpo contribui uma vez: controle de marionete tem prioridade sobre avatar
de Persona, avatar Error e NPC subordinado. Uma entidade controlada como marionete
nao continua contribuindo para seu antigo dono como avatar ou NPC. Vinculos mentais
distintos no mesmo hospedeiro e vinculos de fe sao contabilizados separadamente.

O encerramento da habilidade emprestada nao remove pontos por si so: o que importa
e se o mod principal preserva ou desfaz o vinculo. Nao ha credito permanente no
saldo normal. Dono morto/espectador/nao-Beyonder, fonte morta, perda de controle
ou entidade descarregada nao concedem contribuicao presumida. Nomes e valores
enviados pelo cliente nunca sao aceitos como prova de vinculo ou recompensa.

## Verificacao

```powershell
.\gradlew.bat check
```

`build` tambem executa `check`. Os testes cobrem validacao de Team, consentimento,
persistencia NBT, historico, codecs e permissoes do painel, ordem de renderizacao,
limites de layout, TOML, perda offline e formulas/tolerancias de sanidade.
Nao inicializam uma sessao multiplayer e nao substituem testes dentro do jogo.
Dados sinteticos existem somente em `src/test`, fora do JAR distribuido.

Fontes unicas, recuperacao e persistencia foram testadas manualmente pelo autor
no jogo. O fluxo completo de oracao/convite/aceite entre dois jogadores e a
integracao multiplayer permanecem pendentes de validacao.

## Documentacao

- [Changelog e notas de publicacao](CHANGELOG.md)
- [Desenvolvimento, integracao nativa e limites conhecidos](docs/DEVELOPMENT.md)
- [Dependencia LOTMCraft para compilacao](libs/README.md)

## Licenca

All Rights Reserved. Consulte [LICENSE](LICENSE). LOTMCraft e suas dependencias
pertencem aos respectivos autores e nao sao redistribuidos neste repositorio.

### Dedicated-server loading fix (1.0.3)

Client packet handlers are now created through common-side lazy factories.
Registering overview, Sources and History packets no longer resolves GUI classes
on a dedicated server. `testDedicatedServerLoading` blocks all addon/Minecraft
client classes while resolving the three handler factories and checks the
registration bytecode. This is a regression check, not a full multiplayer session.
The network format remains protocol 8.

### Coleta de fontes por dimensao

Fontes unicas contam somente na dimensao atual do dono/controlador: Team, NPCs,
avatares, marionetes e Personas. Fieis continuam usando vinculos persistentes,
inclusive offline, sem enumerar entidades. Entrar no Nether, por exemplo, pode
reduzir a estabilidade se as fontes ficaram no Overworld; o vinculo nao e apagado.

Um indice de candidatos e compartilhado por dimensao/tick entre jogadores,
historico e sanidade. Valores, Sequence, vida e controlador sao revalidados em
cada consulta; nao existe cache de pontos. O indice expira no tick seguinte e e
invalidado em eventos de entrada/saida de entidades, morte e ciclo de vida do
jogador. O encerramento do servidor limpa as referencias.

Uma troca de dono sem evento nativo e rejeitada pelo dono antigo na revalidacao;
o novo dono aparece no proximo tick (ate um tick de atraso de simulacao).
Consultas manuais ao painel/resumo e verificacoes de avanco forcam a atualizacao
do indice, inclusive para alteracoes feitas no mesmo tick. A coleta nao solicita
chunks nem varre entidades de outras dimensoes.

O teste sintetico com 20 jogadores, dois consumidores no mesmo tick e 20.000
entidades reduziu a enumeracao modelada de 1.600.000 para 20.000 visitas. Isso
valida compartilhamento de trabalho; nao representa um benchmark real de TPS.

## Igreja: missoes, membros e doacoes (1.14.1)

- **Missions** reune as missoes de jogadores e a secao **NPC expeditions**. **NPCs** abre a lista conjunta de Missionario e Aliados, com controles de desenvolvimento; **Player members** na tela Church lista varios jogadores por pagina, em linhas compactas.
- As missoes continuam sendo `Quest` nativas, registradas no LOTMCraft. Aceitacao, progresso, descarte, itens e conclusao passam pelo `QuestManager`; a entrega explicita no altar preserva a validacao de objetivos e consumo de itens no servidor. Os textos resumem objetivo e recompensa.
- Uma quest nativa ativa fora da igreja agora tambem aparece como ativa no altar. E necessario conclui-la ou descarta-la (com confirmacao) antes de aceitar outra. O erro de oferta identifica o motivo especifico, incluindo configuracao, vinculo, distancia, caminho, bloqueio administrativo, quest ativa, limite diario ou cooldown.
- Cada conclusao concede por padrao **50 ancoras normais permanentes ao executor**, alem das **20 para a divindade**. Desde 1.14.4, a recompensa pessoal entra no saldo normal, sem expiracao por missao nem teto temporario de 200. A fe da divindade mantem seus limites e duracao.
- Cooldown individual padrao de **300 segundos entre conclusao e nova aceitacao**, compartilhado entre os tipos de missao e persistente apos reiniciar/relogar. Mantem o intervalo de 24000 ticks para repetir a mesma missao e o limite diario existente. Ajuste `church_missions.player_cooldown_seconds` e `player_faith_per_mission`.
- Bispos recebem por padrao **10%** e pontifices **20%** da reserva passiva atual da igreja como fonte unica de ancoras. Exige Beyonder vivo, vinculo/cargo atuais e altar ativo carregado; sai ao perder o cargo/vinculo e nao reduz a reserva da divindade. Ajustaveis em `church_growth.bishop_anchor_share_percent` e `pontiff_anchor_share_percent`.
- **Growth > Donate held items** aceita ingredientes e caracteristicas para os requisitos restantes do projeto. **Pocoes Beyonder nativas sao armazenadas em Storage > Potions**, nunca consumidas pela expansao. Nao consome excedentes nem materiais de projeto no nivel maximo.
- Pounds e Soli doados vao para um **tesouro persistente**, exibido em Growth. Usa a conversao nativa das receitas: **9 Soli = 1 Pound**. Lideres usam primeiro Pounds inteiros do tesouro para recrutar NPCs ou enviar expedicoes, completando com Pounds pessoais; restos de Soli ficam guardados. O tesouro aceita ate 9.000.000 Soli e nao permite saques livres. O GUI mostra os fundos disponiveis para as acoes.
- Limites de avanco dos NPCs por nivel: **1 -> Seq. 5; 2 -> Seq. 4; 3 -> Seq. 3; 4 -> Seq. 3; 5 -> Seq. 2**. Formula exata, caracteristica consumida e aprovacao continuam obrigatorias. O servidor valida o nivel tambem na aprovacao, impedindo pedidos antigos de contornarem o limite.

Cliente e servidor precisam da mesma versao; protocolo 24. Compilacao e testes automatizados nao substituem a validacao visual e multiplayer dentro do jogo.
## Ajustes 1.14.2

**Storage > Potions** guarda pocoes nativas prontas (Sequences 9-1), com abas, deposito individual/em lote e retirada por lideres. A doacao em Growth tambem transfere a pocao para esse armazenamento. Itens/componentes distintos permanecem separados; a retirada respeita o limite nativo da pilha. Estoque e persistente e tem capacidade independente de 64 unidades por nivel, seguindo `vault_characteristics_per_level`.

Expansao agora exige missoes, 4 x nivel materiais Beyonder e 16 x nivel Pounds do tesouro. A divindade aprova; os fundos sao consumidos somente nessa aprovacao e o saldo excedente permanece. Stone Bricks e ferro nao sao mais aceitos. Materiais do projeto antigo reduzem o custo financeiro pendente (1 Soli por tijolo e 3 por ferro) ate a proxima aprovacao; depois esse credito e encerrado.

Os contadores de populacao agora separam **Villagers / NPCs / Players**. Missionario e aliados entram em NPCs (inclusive em expedicao); jogadores vinculados e a divindade entram em Players. O limite de Villagers se aplica apenas a eles.

As telas exibem menos texto permanente: detalhes de recompensas ficam no dialogo nativo da quest, quantidades e via de acesso ficam nas telas correspondentes. O preview de interface usa dados de exemplo e nao e uma captura dentro do jogo.
## Avisos da igreja (1.14.3)

Avisos comuns de deposito, recrutamento, expedicao e validacao saem do chat. Com um painel do addon aberto, aparecem por seis segundos em uma linha inferior (passe o mouse para ler o texto completo). Fora do painel, aparecem na barra de acao. Mensagens nativas de aceitar, concluir e descartar quests da igreja seguem a mesma rota; quests externas continuam com seus avisos originais. Links clicaveis dos comandos permanecem no chat para manter sua funcionalidade. Relatorios de expedicao continuam registrados no livro.

**Deliver** conclui o contrato pessoal do executor, nao atribui quests a outro jogador. Fiéis aceitam as missoes habilitadas pelo altar/NPC; lideres gerenciam a disponibilidade. Coletas consomem os itens pedidos; cacadas validam o contador do contrato. Recompensas e cooldown pertencem ao executor. Ainda nao ha criacao de encomendas ou atribuicao direta a um jogador especifico. Protocolo 25.
## Recompensa pessoal permanente (1.14.4)

Concluir uma quest da igreja concede por padrao **50 ancoras normais permanentes**, configuradas pela chave existente `church_missions.player_faith_per_mission`. Nao expiram apos 20 minutos e nao possuem o antigo teto temporario de 200. Seguem as mesmas regras gerais das ancoras normais; nao ha nova fonte unica duplicando esse saldo. A divindade continua recebendo fe temporaria separada.

Creditos pessoais antigos ainda validos sao transferidos uma unica vez para o saldo normal ao entrar no servidor. Creditos ja expirados nao sao recriados. Recompensas pendentes novas nao expiram; o contrato e consumido antes de creditar, impedindo premios duplicados por repeticao da entrega. Cooldown individual, repeticao por modelo e limite diario continuam valendo. A notificacao permanece fora do chat.

Na 1.14.5, o padrao de recompensa pessoal sobe para 50. Configuracoes existentes preservam seus valores: se o mundo ainda tiver "player_faith_per_mission = 10", altere para 50 em seu serverconfig/lotm_anchors-server.toml. O cooldown e os demais limites continuam iguais. Pendencias atualizadas em docs/ROADMAP.md.

## Atalhos de interface (1.14.6)

`/church`, `/church advanced missions`, `/church advanced library [pagina]` e `/church advanced growth` abrem diretamente suas secoes do painel, sem listagens clicaveis no chat. Exigem proximidade do altar/NPC, como as acoes dessas telas. Os subcomandos de acao continuam disponiveis e usam avisos discretos. Convites enviados pelo gerenciamento da igreja ou `/church advanced invite` abrem uma janela de aceite/recusa; o servidor revalida destinatario, token, expiracao e elegibilidade pelo mesmo fluxo de fe. Nenhum vinculo e aceito automaticamente. O protocolo passa a 26.

A interface de igreja nao substitui nesta etapa as ofertas de oracao honorifica nem todas as listagens historicas de `/faith`. Isso permanece separado no roadmap.
## Rendimento de expedicoes (1.14.7)

A quantidade agora depende da Sequence real do ingrediente escolhido (inclusive se o sorteio usar o pool de fallback), nao apenas da Sequence do NPC:

| Sequence do ingrediente | Quantidade por sorteio | Limite do mesmo item por expedicao |
|---|---|---|
| 9-8 | 3-6 | Sem teto adicional |
| 7-6 | 2-4 | 4 |
| 5 | 1-2 | 2 |
| 4-1 | 1 | 1 |

Os limites agregam todos os sorteios: repetir o mesmo ingrediente raro nao concede outra unidade. Isso pode reduzir o numero de premios distintos efetivamente entregues; nao ha novo sorteio para contornar o limite. Permanecem as probabilidades 75% da mesma Sequence, 15% uma mais fraca e 10% uma mais forte. Expedicoes ja enviadas preservam os premios pre-sorteados; estoques e registros antigos nao sao alterados. O novo balanceamento vale para novas partidas. Recompensas das quests de jogadores continuam em 50 ancoras permanentes conforme configuracao.
## Custo, risco e livro compacto (1.14.8)

O custo-base configurado em `church_growth.expedition_pound_cost` agora escala com a Sequence real do NPC. Com base 4: Sequences 9/8/7/6/5/4/3/2 custam 4/6/8/12/16/24/40/64 Pounds. A interface calcula o mesmo preco, verifica os fundos e mostra o valor na confirmacao; o servidor revalida e cobra usando o tesouro primeiro.

Ingredientes das Sequences 4/3/2/1 tem respectivamente 35%/50%/65%/80% de chance de nao serem encontrados. Ha um teste compartilhado por Sequence real de ingrediente dentro de cada expedicao: repetir sorteios nao repete o teste nem garante um premio raro. Ingredientes de Sequences inferiores continuam podendo vir; todo o resultado tambem pode ser vazio. Nao ha reembolso: a taxa paga a viagem, e o NPC retorna normalmente apos o prazo. Resultados sao pre-sorteados na partida e persistidos, sem rerrolagem ao recarregar; expedicoes ja enviadas mantem seus premios anteriores. Mantem os limites de quantidade por item da 1.14.7.

O Expedition Journal agora lista uma expedicao por linha, com dia, NPC, caminho/Sequence e resumo dos itens. Cabem varios registros por pagina (8-14 nos tamanhos usuais); o mouse revela a lista completa e o scroll muda a pagina. Retornos vazios mostram No ingredients. O historico existente continua preservado.
## Candidatos e inventario (1.15.0)

**NPCs > Recruit ally** mostra ate quatro candidatos compartilhados pela igreja. Cada um tem nome, caminho, Sequence e preco proprios. Os caminhos exigem conhecimento da formula 9 e a Sequence inicial tambem exige sua formula exata na biblioteca; se ha poucos caminhos conhecidos, eles podem repetir. A lista favorece caminhos e combinacoes diferentes quando possivel. Nao ha mais escolha livre de caminho/nome para aliados. O servo principal continua seguindo a divindade.

Niveis 1/2/3/4/5 permitem contratar ate as Sequences **8/7/6/5/4**; Sequence 9 continua disponivel. Com custo-base 16, Sequences 9/8/7/6/5/4 custam **16/32/48/80/128/256 Pounds**. O tesouro paga primeiro. A lista renova a cada **1200 segundos de simulacao**, ou ao subir o nivel/aprender nova formula. Refresh, fechar o menu e reconectar nao rerrolam as ofertas. Contratar remove apenas a oferta escolhida, que nao reaparece ate renovacao. O servidor valida token, prazo, vagas, conhecimento, nivel, autoridade, fundos e espaco para o corpo; nenhum NPC fisico extra e criado para anunciar as ofertas.

Contratacao nao substitui desenvolvimento: avancar continua exigindo **formula exata conhecida + uma caracteristica do mesmo caminho/Sequence, consumida + aprovacao + nivel da igreja**. Se nao ha caracteristica no Vault, o servidor procura uma correspondente no inventario/hotbar do aprovador, sem precisar coloca-la na mao. O limite normal de desenvolvimento permanece ate Sequence 2 no nivel 5.

**Growth > Donate items**, deposito de formulas da biblioteca e **Storage > Inventory** abrem seletores com inventario e hotbar. Clique num item valido para confirmar ou use o lote. Itens invalidos ficam escurecidos/bloqueados e sao ignorados pelo servidor. Armor/offhand nao entram. Doacoes em lote incluem ingredientes necessarios, moedas e pocoes (guardadas), mas excluem caracteristicas; estas exigem selecao individual. Formula por slot deposita a pilha que couber; limites/variantes e estoque existente sao preservados. Os comandos antigos de mao principal continuam como atalhos opcionais. Protocolo 27; atualize ambos os lados.
## Menu e dissolucao (1.15.1)

`/church` abre gerenciamento sem exigir um altar colocado. `/church create <nome>` continua como atalho direto para fundar antes de colocar o altar. Os demais atalhos antigos ficam em `/church advanced ...`, visivel e acessivel apenas ao dono, reduzindo o autocomplete principal a create/advanced. As acoes comuns sao feitas pelas telas.

A tela principal do altar tem apenas Church, Missions, Library, NPCs e Storage. Doacoes e fontes continuam acessiveis; criacao do servo, membros/cargos, crescimento, reposicionamento, saque e dissolucao ficam no gerenciamento do dono. Membros comuns veem abertura da igreja e saida confirmada; nao recebem botoes destrutivos do fundador. Permissoes de desenvolvimento dos NPCs por cargo continuam sendo validadas como antes.

**Dissolve church** exige ser o dono, confirmacao e nenhum recurso fisico pendente: retire formulas fisicas, caracteristicas, ingredientes e pocoes, esvazie o tesouro e aguarde as expedicoes/estoques de retorno. O menu permite sacar ate uma pilha de moedas por clique, transferindo somente o que couber no inventario e preservando o resto. Isso funciona mesmo se o altar foi quebrado; os demais cofres continuam exigindo seu altar/NPC como antes.

A dissolucao libera membros, cancela convites/contratos e fe temporaria da igreja, dispensa servos sem drops e apaga nivel, formulas conhecidas, candidatos, historico e doacoes ja consumidas no projeto. Ancoras pessoais normais/permanentes sao preservadas. O altar fisico permanece sem vinculo e pode ser quebrado/reutilizado. Servos descarregados sao descartados quando carregarem; contratos de jogadores offline sao limpos no proximo login. Identidade persistente separa igrejas recriadas pelo mesmo fundador para nao herdar a afiliacao antiga de villagers.

Protocolo 28: atualize cliente e servidor. Testes automatizados nao substituem verificacao de convites, saida e dissolucao em multiplayer real.