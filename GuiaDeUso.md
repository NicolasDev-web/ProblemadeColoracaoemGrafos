# Documentação e Guia de Apresentação - Trabalho T5

Este documento visa ajudar na execução e no preparo do seu vídeo explicativo sobre o trabalho.

## 1. Como rodar o código

O projeto foi construído em Java puro, sem uso de bibliotecas externas adicionais, seguindo os padrões do material `algs4`. 

### Passo a passo para execução via terminal:

1. Abra o seu terminal (Prompt de Comando, PowerShell, ou terminal do VS Code).
2. Navegue até a pasta `src` do projeto:
   ```bash
   cd C:\Users\Nicolas\Desktop\TrabalhoT5\src
   ```
3. Compile todos os arquivos `.java`:
   ```bash
   javac -source 8 -target 8 *.java
   ```
4. Execute o programa principal (`Main`) passando o caminho do arquivo de dados como argumento:
   ```bash
   java Main ../dados/brasil.txt
   ```
   *No Windows, se utilizar caminhos completos, use:*
   ```bash
   java Main C:\Users\Nicolas\Desktop\TrabalhoT5\dados\brasil.txt
   ```

A execução irá mostrar a lista de adjacências lida do arquivo, a ordem como cada estado foi colorido, as cores finais e a validação do resultado.

---

## 2. Como explicar o trabalho no vídeo

Ao gravar seu vídeo de 0,5 ponto, estruture sua apresentação nas etapas abaixo para garantir clareza e que você atenda a todos os critérios.

### Roteiro Recomendado:

#### A. Introdução e Modelagem
* **O que falar:** "Este trabalho consiste na aplicação da heurística de coloração de grafos DSatur sobre o mapa político do Brasil."
* **Como explicar a modelagem:** Mostre o arquivo `brasil.txt`. Explique que:
  * A primeira linha (`27`) indica o número de vértices (estados).
  * A segunda linha (`51`) indica o número de arestas (fronteiras terrestres).
  * O arquivo contém os pares de vértices representando que um estado faz fronteira com o outro, sendo o estado de menor índice sempre escrito primeiro para evitar ambiguidades. A ordem dos vértices respeita a ordem alfabética exigida no escopo.

#### B. A Base de Código
* **O que falar:** "Nós implementamos o projeto utilizando Java. Para modelar o grafo, usei a base padrão exigida do *algs4*, com as classes `Graph` e `Bag` para representação em **lista de adjacências**. O grafo é construído sem bibliotecas externas."
* Você pode mostrar rapidamente a classe `Graph.java` e apontar o array de `Bag<Integer>` para evidenciar que utilizou a estrutura correta exigida (Lista de Adjacência).

#### C. O Algoritmo DSatur (O Coração do Trabalho)
* **O que falar:** Vá para o arquivo `GraphColoringDSatur.java`.
* **Explique a Lógica Central:**
  1. **Primeiro Passo:** O algoritmo começa escolhendo o vértice de **maior grau** no grafo para ser colorido primeiro (no código, o estado que faz mais fronteiras terrestres).
  2. **Grau de Saturação (DS):** Explique que, para os próximos passos, o algoritmo sempre busca o vértice não colorido que tem a **maior saturação** (ou seja, o maior número de *cores distintas* já atribuídas aos seus vizinhos). Isso é medido pelo método `getSaturation()`.
  3. **Desempate:** Caso existam vértices com o mesmo grau de saturação, o critério de desempate é o vértice de **maior grau** (aquele com mais fronteiras totais).
  4. **Escolha da Cor (Guloso):** Uma vez selecionado o vértice, o algoritmo varre a vizinhança para encontrar quais cores já estão em uso. Então, ele atribui a menor cor disponível (1, 2, 3...) que ainda não foi usada por nenhum vizinho adjacente.

#### D. Resultados e Validação
* Rode o código no terminal e mostre os resultados sendo impressos.
* **O que falar:** "Na execução, podemos observar na saída:
  * A lista de adjacências gerada;
  * A ordem que o DSatur escolheu para colorir os estados, passo a passo;
  * As cores finais de cada estado e o número total de cores utilizadas. (Vale ressaltar o **Teorema das Quatro Cores**: o Brasil, como um grafo planar, sempre permite uma coloração de até 4 cores, e a nossa heurística tenta alcançar um número próximo ou ideal)."
* **Validação:** Destaque o fim da execução, mostrando a mensagem de que a coloração é válida. Explique que o programa tem um pequeno algoritmo validador no final da `Main` que passa por todas as arestas garantindo que nenhum vértice (estado) adjacente possua a mesma cor.

### Dicas Extras para o Vídeo:
- Seja conciso e vá direto ao ponto. O professor quer ver a execução funcionando e que você entendeu o conceito.
- Não leia os slides ou código como um robô, tente explicar a "ideia lógica" por trás do DSatur (priorizar sempre o vértice que está sob maior restrição de cores no momento).
- Certifique-se de mostrar que os estados mapeados (como AC, AL, AM) seguem rigorosamente a numeração do escopo.
