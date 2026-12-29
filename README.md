# Projeto_EDA_25078_25057
Projeto Final da cadeira de Estrutura de Dados e Algoritmos, elaborado pelo grupo composto por Xavier Margarido Nº25057 e pelo Francisco Duarte Nº25078, trabalho proposto pelo Professor Paulo Santos.

## Objetivo

Implementar a classe `BigInteiro` em Java para aritmética com inteiros de precisão arbitrária (representação interna em `int[]` base `1_000_000_000` em ordem *little-endian* + `int sign`, imutável) e comparar a sua performance com `java.math.BigInteger`.

## Estrutura do Projeto

```text
.
├── pom.xml
└── src
    ├── main/java/pt/ipt/eda/biginteiro
    │   ├── BigInteiro.java
    │   ├── InteiroNaoValido.java
    │   └── Benchmark.java
    └── test/java/pt/ipt/eda/biginteiro
        ├── BigInteiroPart1Test.java
        └── BigInteiroPart2Test.java
```

## Requisitos

- JDK 17+
- Apache Maven 3.8+

## Comandos Úteis

```bash
# Compilar o projeto
mvn compile

# Executar os testes unitários (JUnit 5)
mvn test
```

## Organização de Branches

- `main` — versão estável e integrada do projeto.
- `Xico` — Parte 1 (Francisco Duarte, Nº25078): núcleo, conversões, comparações e aritmética aditiva.
- `Xaves` — Parte 2 (Xavier Margarido, Nº25057): aritmética multiplicativa, teoria dos números e benchmarks.
