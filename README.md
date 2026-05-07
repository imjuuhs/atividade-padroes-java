# Atividade - Padrões de Projeto em Java

Este projeto implementa duas atividades de padrões de projeto:

1. **Factory Method**: criação de personagens de uma plataforma de jogos.
2. **Abstract Factory**: criação de famílias de componentes visuais para Android e iOS.

O projeto foi organizado em Java usando estrutura Maven, compatível com VS Code.

## Como executar no VS Code

1. Abra a pasta `atividade-padroes-java` no VS Code.
2. Instale a extensão recomendada **Extension Pack for Java**, caso o VS Code solicite.
3. Aguarde o VS Code carregar o projeto Maven.
4. Execute a classe `Main.java`.

## Como executar pelo terminal

Na raiz do projeto, execute:

```bash
mvn compile exec:java
```

Também é possível executar separadamente:

```bash
mvn exec:java -Dexec.mainClass="br.com.atividade.factorymethod.TesteFactoryMethod"
mvn exec:java -Dexec.mainClass="br.com.atividade.abstractfactory.TesteAbstractFactory"
```

## Estrutura

```text
src/main/java/br/com/atividade/
 ├── Main.java
 ├── factorymethod/
 │   ├── Personagem.java
 │   ├── Zumbi.java
 │   ├── Robo.java
 │   ├── Alien.java
 │   ├── PersonagemFactory.java
 │   ├── ZumbiFactory.java
 │   ├── RoboFactory.java
 │   ├── AlienFactory.java
 │   └── TesteFactoryMethod.java
 └── abstractfactory/
     ├── Botao.java
     ├── CampoTexto.java
     ├── Janela.java
     ├── UIFactory.java
     ├── AndroidBotao.java
     ├── AndroidCampoTexto.java
     ├── AndroidJanela.java
     ├── AndroidFactory.java
     ├── IOSBotao.java
     ├── IOSCampoTexto.java
     ├── IOSJanela.java
     ├── IOSFactory.java
     ├── AplicativoMobile.java
     └── TesteAbstractFactory.java
```

## Explicação resumida

Na primeira atividade foi utilizado o padrão **Factory Method**. A interface `Personagem` define os comportamentos comuns dos personagens. As classes `Zumbi`, `Robo` e `Alien` implementam esses comportamentos. A criação dos personagens é delegada para subclasses específicas de `PersonagemFactory`, permitindo adicionar novos personagens sem alterar o código já existente.

Na segunda atividade foi utilizado o padrão **Abstract Factory**. A interface `UIFactory` define métodos para criar uma família de componentes visuais relacionados: `Botao`, `CampoTexto` e `Janela`. As fábricas concretas `AndroidFactory` e `IOSFactory` garantem que todos os componentes criados pertençam à mesma plataforma, evitando misturar componentes Android com iOS.
