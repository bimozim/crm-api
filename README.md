# Vivemed CRM — Backend

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.1-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)

API REST do **Vivemed CRM**, projeto de estudo e portfólio para organizar clientes, oportunidades de venda e atividades comerciais. Este repositório contém o backend; a interface está em [crm-web](https://github.com/bimozim/crm-web).

> **Status:** projeto em desenvolvimento. Não é apresentado como uma solução comercial pronta para produção. O repositório inclui dados fictícios de demonstração.

## Funcionalidades presentes no código

- **Clientes:** cadastrar, consultar, pesquisar por nome, editar, ativar e desativar; a listagem da API é paginada.
- **Oportunidades:** cadastrar e editar negócios vinculados a clientes, com valor, previsão de fechamento, observações e estágios do funil.
- **Funil comercial:** movimentar oportunidades entre *Lead*, *Contato realizado*, *Proposta*, *Negociação*, *Ganho* e *Perdido*.
- **Atividades:** registrar ligações, reuniões, tarefas e acompanhamentos; consultar, filtrar por status, concluir, cancelar e reabrir.
- **Tratamento de requisições:** validação de entrada e respostas de erro estruturadas.
- **Persistência:** PostgreSQL com Spring Data JPA, Hibernate e migrations Flyway.
- **Demonstração:** migration com registros fictícios de clientes, oportunidades e atividades.

## Tecnologias

| Camada | Ferramentas |
| --- | --- |
| Linguagem | Java 21 |
| Backend | Spring Boot 4.1.1, Spring Web MVC |
| Persistência | Spring Data JPA, Hibernate, PostgreSQL |
| Evolução do banco | Flyway |
| Validação | Jakarta Bean Validation |
| Build | Maven Wrapper |
| Ambiente local | Docker e Docker Compose |

O código está organizado por domínio (**customer**, **opportunity** e **activity**) com pacotes de API/DTOs, aplicação, domínio e persistência.

## Como executar localmente

### Pré-requisitos

- JDK 21;
- Docker com Compose;
- Git.

### 1. Clone o projeto

```bash
git clone https://github.com/bimozim/crm-api.git
cd crm-api
```

### 2. Configure o ambiente

```bash
cp .env.example .env
```

Edite `.env` e defina um banco e credenciais locais. O exemplo utiliza `DB_HOST=localhost` e `DB_PORT=5433`. Não publique o arquivo com segredos.

### 3. Inicie o PostgreSQL

```bash
docker compose up -d
```

### 4. Inicie a API

```bash
./mvnw spring-boot:run
```

No Windows, utilize `mvnw.cmd spring-boot:run`.

A aplicação utiliza por padrão a porta **8080** e aplica as migrations do Flyway na inicialização. Verifique o endpoint de saúde:

```text
GET http://localhost:8080/api/v1/health
```

### Endpoints principais

| Método | Caminho | Finalidade |
| --- | --- | --- |
| GET / POST | `/api/v1/customers` | Listar / cadastrar clientes |
| GET / PUT | `/api/v1/customers/{id}` | Consultar / editar cliente |
| PATCH | `/api/v1/customers/{id}/activate` | Ativar cliente |
| PATCH | `/api/v1/customers/{id}/deactivate` | Desativar cliente |
| GET / POST | `/api/v1/opportunities` | Listar / cadastrar oportunidades |
| PUT | `/api/v1/opportunities/{id}` | Editar oportunidade |
| PATCH | `/api/v1/opportunities/{id}/stage` | Alterar etapa do funil |
| GET / POST | `/api/v1/activities` | Listar / cadastrar atividades |
| GET | `/api/v1/activities/{id}` | Consultar atividade |
| PATCH | `/api/v1/activities/{id}/complete` | Concluir atividade |
| PATCH | `/api/v1/activities/{id}/cancel` | Cancelar atividade |
| PATCH | `/api/v1/activities/{id}/reopen` | Reabrir atividade |

Para consultar clientes, a listagem aceita o parâmetro `search`; atividades aceitam `status`.

## Execução e segurança

O projeto contém um `Dockerfile`, configuração local de PostgreSQL via Compose e um `render.yaml` para implantação. A presença desses arquivos não significa que a implantação pública tenha sido homologada. Antes de usar dados reais, é necessário revisar autenticação, autorização e proteção dos endpoints.

## Frontend

Interface web: **[bimozim/crm-web](https://github.com/bimozim/crm-web)**.

---

Desenvolvido como projeto de aprendizado em desenvolvimento backend Java e APIs REST.
