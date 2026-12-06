# Finance App

Aplicação pessoal de controle financeiro: receitas, despesas e investimentos
por conta e categoria, com painel mensal. Backend em Java Spring Boot e
frontend em React + TypeScript, instalável como PWA.

## Tecnologias

- Backend: Java 21, Spring Boot, Spring Data JPA, Spring Security, Flyway
- Frontend: React, TypeScript, Material UI, Vite
- Banco de dados: PostgreSQL 16
- Infraestrutura local: Docker Compose

## Estrutura

- `backend/`: API REST (arquitetura hexagonal, monólito modular)
- `frontend/`: aplicação web
- `docs/`: requisitos, arquitetura, banco de dados e decisões (ADRs)

## Como rodar o banco local

1. Copie `.env.example` para `.env` e ajuste a senha.
2. Suba o banco: `docker compose up -d`
3. Confira: `docker compose ps` (o serviço `banco` deve estar "healthy")

## Documentação

Veja a pasta `docs/`.