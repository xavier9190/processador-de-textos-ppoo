# Exercício 5 — Processador de Textos (Padrão Template Method)

**Disciplina:** Padrões de Projetos Orientados a Objetos (PPOO) — IFPE Campus Belo Jardim  
**Atividade:** Lista de Exercícios Avaliativa II (Questão 5 — Processador de Textos)  
**Dupla:** Xavier e Danniel

## Sobre a solução

O sistema unifica os processadores `TudoMaiuscula` e `TudoMinuscula` aplicando o padrão **Template Method** na classe abstrata `ProcessadorTexto`, que define o esqueleto do algoritmo (`processarTexto`) e compartilha os passos comuns (`extrairCaracteres` e `juntarCaracteres`), delegando apenas a transformação específica (`converterCaracteres`) às subclasses.

## Como compilar e executar

```powershell
javac -d out src/*.java
java -cp out Main
```

## Documentação do uso de IA

### Prompt utilizado
> "Dessa lista, fazer apenas o quinto exercício, que é o de Processador de Textos. Com isso, quero um passo a passo para terminar a questão, em que cada passo será um commit que farei. Leia as instruções para fazer isso."

A evolução da refatoração foi dividida em commits curtos, separando a superclasse abstrata, as subclasses concretas, a classe de demonstração e a documentação.

### Ajustes e decisões técnicas sobre a solução
1. **Eliminação de duplicação de `extrairCaracteres` e `juntarCaracteres`:**  
   No código original do enunciado, `TudoMaiuscula` e `TudoMinuscula` repetiam os métodos de extração e junção de caracteres. Ambos foram promovidos para métodos concretos `protected` em `ProcessadorTexto`.
2. **Template Method marcado como `final` (`processarTexto`):**  
   Definir o método modelo como `final` impede que subclasses alterem a ordem fixa das etapas (extrair → converter → juntar), além de incluir verificação contra `null`.
3. **Conversão caractere a caractere com `Character.toUpperCase` / `Character.toLowerCase`:**  
   Em vez de atalhos sobre `String`, a implementação nas subclasses atua diretamente sobre o array `char[]`, respeitando o fluxo definido pelo algoritmo base.
