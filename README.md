# Trabalho T5 - DSatur (Coloração de Grafos)

Implementação do algoritmo DSatur para coloração de vértices utilizando como base o mapa político do Brasil.

O mapa foi modelado como um grafo não direcionado, onde os vértices representam as unidades federativas e as arestas representam as fronteiras terrestres.

## Estrutura de Diretórios
```
T5/
├── README.md
├── T5.md (Guia de Execução e Apresentação)
├── dados/
│   └── brasil.txt
└── src/
    ├── Bag.java
    ├── Graph.java
    ├── GraphColoringDSatur.java
    ├── In.java
    └── Main.java
```

## Como compilar e executar
Acesse a pasta `src` pelo terminal e digite:
```bash
javac -source 8 -target 8 *.java
java Main ../dados/brasil.txt
```

Para mais instruções, consulte o arquivo `T5.md` contido neste mesmo diretório.
