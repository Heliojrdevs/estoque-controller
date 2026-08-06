# Sistema de Gestão de Estoque e Vendas

Sistema em Java puro (sem frameworks) para controle de estoque de uma loja, com persistência em PostgreSQL via JDBC. Projeto construído com foco em fundamentos: arquitetura em camadas, JDBC manual, tratamento de exceções e boas práticas de banco de dados — antes de qualquer abstração de framework.

## 🚀 Funcionalidades

- Cadastro, listagem, busca, atualização e remoção de produtos (CRUD completo)
- Validação de regras de negócio (preço > 0, estoque não negativo)
- Persistência real em banco PostgreSQL
- Interface via console (menu interativo)

## 🛠️ Tecnologias

- **Java 21** (sem frameworks — JDBC puro)
- **PostgreSQL** como banco relacional
- Arquitetura em camadas: `model`, `dao`, `exception`, `util`

## 📐 Arquitetura

```
src/
├── model/       → Entidades de domínio (Produto)
├── dao/         → Acesso a dados via JDBC (ProdutoDao)
├── exception/   → Exceções customizadas de regra de negócio
├── util/        → Conexão com banco de dados
└── Main.java    → Menu de console
```

## 🗃️ Modelo de dados

Banco relacional com 4 tabelas (produto, cliente, venda, item_venda), incluindo chaves estrangeiras, constraints `CHECK` para regras de negócio (ex: preço > 0, quantidade ≥ 0) e valores `DEFAULT` para timestamps.

## ▶️ Como rodar

### Pré-requisitos
- JDK 21+
- PostgreSQL instalado e rodando
- Driver JDBC do PostgreSQL ([download](https://jdbc.postgresql.org/download/))

### Passos

1. Clone o repositório
```bash
git clone https://github.com/Heliojrdevs/estoque-controller.git
```

2. Crie o banco de dados PostgreSQL e execute o schema (disponível em `schema.sql`)

3. Configure a senha do banco como variável de ambiente `DB_PASSWORD` (o projeto não usa senha hardcoded, por segurança)

4. Compile e rode `Main.java` pela sua IDE de preferência (adicionando o driver JDBC do PostgreSQL ao classpath)

## 🧭 Roadmap

- [x] CRUD de Produto
- [ ] CRUD de Cliente
- [ ] Registro de Vendas com baixa automática de estoque
- [ ] Relatórios de vendas
- [ ] Migração para Spring Boot

## 📝 Sobre o projeto

Este projeto foi construído deliberadamente **sem frameworks** numa primeira fase, como exercício de fundamentos — entender o que ferramentas como Spring Boot automatizam por baixo dos panos (conexão, mapeamento objeto-relacional, injeção de dependência) antes de depender delas.