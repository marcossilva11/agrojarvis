# AgroJARVIS

## Descrição

O AgroJARVIS é um assistente agrícola desenvolvido para o Global Solution, com o objetivo de apresentar informações geradas a partir de análises de dados agrícolas realizadas em Python utilizando Pandas.

O sistema simula um assistente capaz de receber consultas e retornar respostas baseadas nos insights obtidos durante o processo de análise de dados.

---

## Objetivo

Demonstrar a aplicação dos conceitos de Domain Driven Design (DDD) em um cenário de agricultura inteligente, integrando Engenharia de Software e Data Science.

---

## Conceitos DDD Utilizados

### Entidades

- Plantacao
- Regiao
- RegistroAgricola
- Consulta

### Value Object

- CondicaoClimatica

### Serviços de Domínio

- AnaliseAgricolaService
- AssistenteAgricolaService

### Eventos de Domínio

- PerguntaRecebida
- DadosConsultados
- RespostaGerada

### Repositórios

- PlantacaoRepository
- RegiaoRepository
- RegistroAgricolaRepository
- ConsultaRepository
- ResultadoAnaliseRepository

---

## Integração com Data Science

As análises estatísticas são realizadas em Python utilizando Pandas.

O módulo Java consome os resultados dessas análises e os apresenta ao usuário por meio do AgroJARVIS. Nesta versão acadêmica, a integração foi simulada utilizando repositórios mockados.

---

## Estrutura do Projeto

```text
src/main/java

application
domain
 ├─ entity
 ├─ valueobject
 ├─ repository
 ├─ service
 └─ event

infrastructure
 └─ repository
```

---

## Como Executar

1. Abrir o projeto no IntelliJ IDEA.
2. Executar a classe `Main`.
3. Selecionar uma opção no menu.
4. Visualizar a resposta retornada pelo AgroJARVIS.

---

## Tecnologias Utilizadas

- Java
- Maven
- Git
- GitHub

---

## Autores

- Daniel Laureano da Luz - RM565899
- Lucas Toledo Cortonezi - RM563271
- Marcos Antonio da Silva - RM566451
- Paulo Gustavo Pessoa da Silva - RM566194
- Rone Cruz Santos - RM566558

