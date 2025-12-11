# Sistema de Gerenciamento de Atendimento

Este é um projeto que simula um sistema 
básico de atendimento para um cenário com
caixas/guiches, separando clientes em filas
 prioritárias e comuns. Utilizando de filas
(para controle do sistema de atendimento) e
pilhas (para gerar relatórios e desfazer 
atendimento).

## Funcionalidades

O sistema de atendimento oferece 
as seguintes opções através de um menu 
interativo:

Opção 1 - **Adicionar novo Cliente:**
Permite registrar um novo cliente na fila, 
especificando o nome e o tipo de atendimento
(**Comum** ou **Prioritário**).

Opção 2 - **Chamar Próximo Cliente (Atender):** 
 Simula o atendimento do próximo cliente. 
Prioriza a fila de clientes **Prioritários**
e, em seguida, a fila **Comum**.

Opção 3 - **Desfazer Último Atendimento:** 
Reverte o último atendimento realizado, 
movendo o cliente de volta para sua 
respectiva fila (comum ou prioritária).

Opção 4 - **Gerar Relatório:** Exibe um 
relatório completo com o total de clientes 
atendidos, o estado atual das filas (tamanho
e próximo cliente) e o histórico detalhado 
dos atendimentos concluídos.

Opção 0 - **Sair:** Encerra a aplicação.

## Como Funciona

O projeto é estruturado em classes que 
representam os conceitos fundamentais do 
sistema de atendimento e das estruturas de 
dados utilizadas.

### 1. Main ###

É a classe principal, ela contém as os metodos 
voltados a interação com o usuario, sendo 
responsavel por:

* **Exibir Menu** interativo ao usuario.
* **Adicionar Cliente**, ele permite ao usuario inserir os dados do cliente (nome e prioridade) para adiciona-lo as respectivas filas.
* **Chamar próximo cliente**, permite ao usuario administrar a fila (chamando o método SistemaAtendimento.proximoCliente).

### 2. Cliente ###

É a classe que armazena os dados do cliente, como:

* **Nome**
* **Tipo de atendimento** (Prioritário ou comum)
* **Prioridade** (1 para prioritário e 0 para comum, para facilitar a utilização das prioridades no código).
* **Tempo de atendimento** (Quando os caixas estiverem ocupados, o tempo de espera sera de 5 min por atendimento).
* **Tempo de chegada** (Registra em quanto tempo o cliente chegou)
* **Atendente** (identifica quem realizou o atendimento, existem 5 atendentes no total que estaram livres no começo do atendimento, e assim q os 5 estiverem atendendo algum cliente, o proximo cliente ira ser atendido pelo primeiro atendente novamente, feito através de um loop).

### 3. No ###

Esta é uma fundamental do projeto que permite a construção das estruturas dados (fila e pilha). Cada "No" funciona como um bloco em uma lista encadeada, armazenando um cliente e a referência para o próximo bloco da lista.

O que esta sendo armazenado no "No":

* **private Cliente cliente:** Variável que armazena o objeto Cliente que está sendo enfileirado ou empilhado.
* **No next:** Variável que armazena a referência para o próximo No na sequência da Fila ou Pilha.

Métodos:
* **preencher:** Inicializa o nó, atribuindo o objeto Cliente e garantindo que o next seja null.
* **getCliente:** Retorna o objeto Cliente que está armazenado neste nó.

### 4. Fila ###

Esta classe implementa a estrutura de dados Fila, ela é utilizada separadamente para a fila Comum e a fila Prioritária.

Métodos:
* **enqueue:** Adiciona um novo Cliente ao final da fila.
* **dequeue:** Remove e retorna o Cliente que está no início da fila (o próximo a ser atendido). Se a fila estiver vazia, retorna null.
* **peek:** Retorna o Cliente que está no início da fila, mas não o remove. É usado para inspecionar o próximo sem alterar a fila.
* **size:** Retorna o número atual de clientes na fila.
* **isEmpty:** Verifica e retorna true se a fila estiver vazia, ou false caso contrário.

### 5. Pilha ###

Esta classe implementa a estrutura de dados Pilha, usada para armazenar o histórico dos atendimentos concluídos e para desfazer atendimentos. Diferente da fila, aqui o último a entrar é o primeiro a sair, assim funcionando como uma pilha de fato.

Métodos:
* **isEmpty:** Verifica e retorna true se a fila estiver vazia, ou false caso contrário.
* **push:** Adiciona um novo Cliente ao topo da pilha.
* **pop:** Remove e retorna o Cliente que está no topo da pilha (o último a ser atendido). Se a pilha estiver vazia, retorna null.
* **peek:** Retorna o Cliente que está no topo da pilha, mas não o remove. É usado para inspecionar o último atendido.
* **size:** Retorna o número atual de clientes no histórico (na pilha).

### 6. SistemaAtendimento ###
Esta é a classe que controla e gerência toda a lógica do código, a prioridade de atendimento e a simulação de tempo. Ela integra todas as outras classes (Cliente, Fila, Pilha) para executar as funcionalidades do menu.

Atributos Principais:
* **filaComum e filaPrioridade:** Aqui as filas foram Instanciado e onde os nós serão armazenados (de acordo com sua prioridade).
* **pilha:** Aqui Pilha foi Instanciado para ser usada para armazenar o histórico de atendimentos concluídos.
* **atendentes:** Um array que contém os nomes dos 5 atendentes disponíveis no sistema (Ana, Pedro, Guilherme, Carla, Vitor).
* **proximoAtendente:** Um índice que controla qual atendente será o próximo, usando um loop para percorrer entre os 5 atendentes (depois do quinto atendente ele retorna para o primeiro).
* **tempoTotalAtendimento:** Contador que simula o tempo total decorrido na simulação.
* **clientesAtendidosTotal:** Contador para que o "mostrarRelatorio" possa retornar a quantidade de clientes atendidos.
* **relogioChegada:** Um contador que simula o tempo em que os clientes chegam (incrementa em 5 minutos a cada novo cliente).


Métodos:
* **SistemaAtendimento:** Construtor que inicializa as filas e a pilha ao iniciar o sistema.
* **addCliente:** Adiciona o cliente à fila correta (filaComum ou filaPrioridade) com base em sua prioridade e registra seu tempoChegada.
* **proximoCliente:** Implementa a prioridade de atendimento. Verifica se a filaPrioridade está vazia e, se não estiver, chama o cliente dela. Caso contrário, chama da filaComum. Leva o cliente até próximo atendente disponível e o armazena no histórico (na pilha).
* **desfazerUltimoAtendimento:** Utiliza o método "pop" da pilha para retirar o último cliente atendido e o recoloca em sua fila de espera original usando "addCliente".
* **gerarRelatorio:** Exibe o status atual do sistema (tamanho das filas e histórico). Para exibir o histórico sem esvaziar a pilha, utilizamos uma pilhaTemporaria para guardar os dados e depois os devolve a pilha principal.
* **peekPrioridade, sizePrioridade, peekComum, sizeComum:** Métodos que auxiliam o acesso a informações sobre o estado das filas.
