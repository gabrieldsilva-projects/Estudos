# 📘 Estrutura FOR em Java

> Material de estudo baseado nas aulas do **Prof. Dr. Nélio Alves**.

**Esturura de controle** que **repete** um bloco de comando **para** um certo **intervalo de valores.**

> Quando user: quando se sabe previamente a quantidade de repetições, ou o intervalo de valores.

## Sintaxe / regra

```java
for (inicio ; condição ; incremento) {
    comando 1
    comando 2
}
```

| Parâmetro | Explicação |
| :---: | :---: |
| Inicio | Executa somente na primeira vez |
| Condição | **V:** executa e volta; **F:** pula fora
| Incremeto | Executa toda vez depois de voltar | 

**Importante!**

A estrutura FOR é ótima pra se fazer uma repetição baseada em uma CONTAGEM

**Exemplo:**

```java
for (int i = 0; i < 5; i++) {
    System.out.println("Valor de i: " + i);
}
```

**Saída**
```txt 
Valor de i: 0
Valor de i: 1
Valor de i: 2
Valor de i: 3
Valor de i: 4
```

**Contagem Regressiva**

```java
for (int i = 4; i >= 0; i--) {
    System.out.println("Valor de i: " + i);
}
```

**Saída**
```txt 
Valor de i: 4
Valor de i: 3
Valor de i: 2
Valor de i: 1
Valor de i: 0
```