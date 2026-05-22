# hospital_aps

# Sistema Hospitalar com Padrão Singleton

Sistema desenvolvido para a disciplina de Análise e Projeto de Sistemas do curso de Engenharia de Software do Centro Universitário de Brasília.

O projeto consiste em um sistema hospitalar orientado a objetos responsável pelo gerenciamento de:

* pacientes;
* médicos;
* exames laboratoriais.

A aplicação foi desenvolvida em Java utilizando conceitos de:

* Programação Orientada a Objetos (POO);
* UML;
* Design Patterns;
* arquitetura modular.

O principal objetivo do projeto foi aplicar o padrão criacional Singleton para garantir o gerenciamento centralizado das informações do sistema.

---

# Tecnologias Utilizadas

* Java
* Visual Studio Code
* UML
* GitHub

---

# Conceitos Aplicados

* Encapsulamento
* Classes e Objetos
* Enumerações (Enum)
* Listas Dinâmicas (`ArrayList`)
* Arquitetura Singleton
* Modelagem UML

---

# Estrutura do Projeto

```text id="y2m9md"
hospital_aps
│
├── Main.java
├── Paciente.java
├── Medico.java
├── Exame.java
├── SistemaHospitalar.java
└── StatusExame.java
```

---

# Funcionamento do Sistema

O sistema permite:

* cadastro de pacientes;
* cadastro de médicos;
* solicitação de exames;
* atualização de status dos exames;
* visualização de histórico médico.

---

# Padrão Singleton

O padrão Singleton foi aplicado na classe:

```text id="2cvv0q"
SistemaHospitalar.java
```

Seu objetivo é garantir:

* uma única instância do sistema;
* centralização das informações;
* integridade dos dados;
* controle global da aplicação.

---

# Como Executar

## Instalar extensões no VS Code

* Extension Pack for Java
* Language Support for Java(TM) by Red Hat

---

## Compilar o projeto

```bash id="bd0n3z"
javac *.java
```

---

## Executar o sistema

```bash id="ys7jv1"
java Main
```

---

# Exemplo de Saída

```text id="zy0s0z"
Paciente cadastrado: Maria
Médico cadastrado.

Médico Dr. Carlos solicitou o exame Hemograma para o paciente Maria

Histórico de exames de Maria
- Hemograma | Status: EM_ANALISE

Pacientes cadastrados:
- Maria
```

---

# Objetivo Acadêmico

Este projeto foi desenvolvido com o objetivo de aplicar conceitos de:

* Engenharia de Software;
* Programação Orientada a Objetos;
* UML;
* padrões de projeto;
* arquitetura de software.

---

# Autoria

Projeto desenvolvido para fins acadêmicos na disciplina de Análise e Projeto de Sistemas.
