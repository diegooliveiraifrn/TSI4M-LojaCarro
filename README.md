# LojaCarro

Sistema web para gerenciamento de uma loja de veículos, com catálogo de automóveis, cadastro e autenticação de usuários e gerenciamento de agendamentos de test drive.

## 1. Descrição do sistema

O LojaCarro é uma aplicação web desenvolvida para facilitar a consulta de veículos e o gerenciamento de uma loja de automóveis.

O sistema possui funcionalidades de:
- Listagem e consulta de veículos.
- Cadastro e login de usuários.
- Consulta de agendamentos.
- Gerenciamento administrativo de usuários e veículos.

## 2. Tecnologias utilizadas

**Backend**
- Java 17
- Spring Boot 3.5.7
- Spring Data JPA e Hibernate
- Spring Security e JWT
- Maven

**Frontend**
- Vue 3
- Vite 5
- Vue Router
- Axios
- JavaScript e CSS

**Banco de dados e mensageria**
- MySQL
- RabbitMQ

**Infraestrutura**
- AWS EC2
- Git e GitHub

*Observação: o roteiro do trabalho menciona Angular em seus requisitos de frontend, mas a implementação deste projeto utiliza Vue 3 com Vite.*

## 3. Arquitetura da aplicação

A aplicação utiliza arquitetura cliente-servidor, dividida em frontend, backend e serviços de infraestrutura.

- **Frontend:** desenvolvido em Vue 3, responsável pela interface e interação com o usuário.
- **Backend:** desenvolvido em Spring Boot, responsável pelas regras de negócio, autenticação e disponibilização da API REST.
- **Banco de dados:** MySQL, utilizado para persistência das informações.
- **Mensageria:** RabbitMQ, utilizado na comunicação relacionada aos logs.

Fluxo da aplicação:

```text
Usuário
   |
   v
Frontend Vue 3 + Vite
   |
   | HTTP / JSON + JWT
   v
Backend Spring Boot
   |
   +----------> MySQL
   |
   +----------> RabbitMQ
```

## 4. Instruções para executar o backend

**Pré-requisitos:**
- JDK 17 instalado.
- MySQL instalado e em execução.
- RabbitMQ instalado e em execução.

Na raiz do projeto, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Para gerar o arquivo JAR:

```powershell
.\mvnw.cmd clean package
```

Para executar o JAR gerado:

```powershell
java -jar target/LojaCarro-0.0.1-SNAPSHOT.jar
```

O arquivo gerado fica em `target/LojaCarro-0.0.1-SNAPSHOT.jar`.

## 5. Instruções para executar o frontend

**Pré-requisitos:**
- Node.js instalado.
- npm instalado.

Acesse a pasta do frontend:

```powershell
cd lojacarro-frontend
```

Instale as dependências:

```powershell
npm install
```

Execute o projeto:

```powershell
npm run dev
```

O Vite disponibilizará o endereço local, normalmente:

```text
http://localhost:5173/
```

Para gerar a versão de produção:

```powershell
npm run build
```

## 6. Configuração do banco de dados

O projeto
