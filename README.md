# Desafio POO - Digital Innovation One

## Sobre o Projeto

Sistema de gerenciamento de Bootcamp desenvolvido em Java utilizando os conceitos de Programação Orientada a Objetos (POO). O projeto simula um ambiente de aprendizado onde desenvolvedores podem se inscrever em bootcamps, progredir nos estudos e acumular experiência (XP).

## Conceitos de POO Aplicados

### Abstração
- Classe abstrata `Conteudo` que define a estrutura base para Cursos e Mentorias
- Método abstrato `calcularXp()` implementado de forma específica em cada subclasse

### Encapsulamento
- Atributos privados com acesso controlado via getters e setters
- Proteção dos dados internos das classes

### Herança
- `Curso` e `Mentoria` herdam de `Conteudo`
- Reaproveitamento de código e extensão de funcionalidades

### Polimorfismo
- Implementação específica do método `calcularXp()` em cada tipo de conteúdo
- Tratamento uniforme de diferentes tipos de conteúdo através da superclasse

## Estrutura do Projeto

```
desafio-poo-dio/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── dio/
│   │               ├── App.java
│   │               └── dominio/
│   │                   ├── Bootcamp.java
│   │                   ├── Conteudo.java
│   │                   ├── Curso.java
│   │                   ├── Dev.java
│   │                   └── Mentoria.java
│   └── test/
│       └── java/
│           └── com/
│               └── dio/
│                   └── AppTest.java
├── pom.xml
└── README.md
```

## Classes do Domínio

### Conteudo (Abstrata)
- **Atributos:** titulo, descricao, XP_PADRAO
- **Método Abstrato:** calcularXp()

### Curso
- **Herda de:** Conteudo
- **Atributos:** cargaHoraria
- **XP Calculado:** XP_PADRAO + cargaHoraria

### Mentoria
- **Herda de:** Conteudo
- **Atributos:** data
- **XP Calculado:** XP_PADRAO + 20

### Bootcamp
- **Atributos:** nome, descricao, dataInicial, dataFinal
- **Coleções:** conteudos (Set), devsInscritos (Set)

### Dev
- **Atributos:** nome
- **Coleções:** conteudosInscritos (Set), conteudosConcluidos (Set)
- **Métodos:** inscreverBootcamp(), progredir(), calcularTotalXp()

## Funcionalidades do Sistema

### Menu Principal

1. **Cadastrar Dev**
   - Permite registrar um novo desenvolvedor no sistema
   - Solicita o nome do desenvolvedor

2. **Listar Bootcamp**
   - Exibe informações completas do bootcamp
   - Mostra todos os conteúdos disponíveis com seus respectivos XP
   - Apresenta quantidade de desenvolvedores inscritos

3. **Inscrever Dev no Bootcamp**
   - Matricula o desenvolvedor cadastrado em todos os conteúdos do bootcamp
   - Adiciona o dev à lista de inscritos do bootcamp

4. **Progredir nos Estudos**
   - Conclui o próximo conteúdo da fila de estudos
   - Move o conteúdo de "inscritos" para "concluídos"
   - Acumula XP do conteúdo concluído

5. **Exibir Status do Dev**
   - Mostra informações completas do desenvolvedor
   - XP total acumulado
   - Lista de conteúdos concluídos
   - Lista de conteúdos pendentes

## Tecnologias Utilizadas

- **Java 21**
- **Maven 3.x**
- **Maven Exec Plugin 3.1.0**

## Requisitos

- JDK 21 ou superior
- Maven 3.x ou superior

## Como Executar

### Compilar o projeto

```bash
mvn clean compile
```

### Executar o projeto

```bash
mvn exec:java
```

### Executar testes

```bash
mvn test
```

## Exemplo de Uso

```
========================================
   SISTEMA DE GERENCIAMENTO - BOOTCAMP
========================================
[1] Cadastrar Dev
[2] Listar Bootcamp
[3] Inscrever Dev no Bootcamp
[4] Progredir nos Estudos
[5] Exibir Status do Dev
[0] Sair
========================================
Escolha uma opcao: 1

--- CADASTRO DE DEV ---
Digite o nome do Dev: João Silva
Dev João Silva cadastrado com sucesso!
```

## Conteúdos do Bootcamp

### Cursos
1. **Curso de Java Básico** - Introdução à linguagem Java (8h) - XP: 18
2. **Curso de POO em Java** - Programação Orientada a Objetos (12h) - XP: 22
3. **Curso de Collections** - Estruturas de dados em Java (10h) - XP: 20

### Mentorias
1. **Mentoria de Java** - Tirando dúvidas sobre Java - XP: 30
2. **Mentoria de POO** - Boas práticas de POO - XP: 30

## Fluxo de Uso Recomendado

1. Cadastrar um desenvolvedor
2. Listar o bootcamp para conhecer os conteúdos
3. Inscrever o desenvolvedor no bootcamp
4. Progredir nos estudos (repetir até concluir todos os conteúdos)
5. Exibir status para acompanhar o progresso

## Observações Técnicas

- Utiliza `LinkedHashSet` para manter a ordem de inserção dos conteúdos
- Sistema de XP baseado em constante padrão + valor específico de cada conteúdo
- Validações de entrada para evitar erros de execução
- Menu interativo com tratamento de exceções

## Autor

Projeto desenvolvido como desafio do Bootcamp Java Developer da Digital Innovation One (DIO).

## Licença

Este projeto é de código aberto e está disponível para fins educacionais.
