# Payment System Demo

Este projeto é um **sistema de pagamentos distribuído** usando arquitetura de microsserviços com **Spring Boot**, **RabbitMQ** e **PostgreSQL (H2 em memória por enquanto)**.

## 📂 Estrutura do Projeto

```
payment-system-demo-v2/
├── api-gateway/        # Microsserviço que expõe a API REST e publica mensagens no RabbitMQ
├── worker/             # Microsserviço que consome mensagens do RabbitMQ e processa pagamentos
├── common/             # Módulo compartilhado (DTOs e classes utilitárias)
├── docker-compose.yml  # Subida de dependências externas (RabbitMQ, PostgreSQL futuramente)
├── init.sql            # Script inicial de banco (PostgreSQL)
├── pom.xml             # POM raiz (multi-módulo)
└── README.md           # Este arquivo
```

## 🚀 Como rodar o projeto

### 1. Pré-requisitos
- **Java 17+** (recomendado 21)
- **Maven 3.8+**
- **Docker** e **Docker Compose** (para RabbitMQ e banco)

### 2. Subir dependências externas
No diretório raiz do projeto:

```bash
docker-compose up -d
```

Isso sobe o **RabbitMQ** na porta `5672` e o painel de administração em `http://localhost:15672`  
Usuário/senha padrão: `guest / guest`

### 3. Build do projeto
Na raiz:

```bash
mvn clean install -U
```

Isso compila os 3 módulos (`common`, `api-gateway`, `worker`).

### 4. Rodar os microsserviços

- API Gateway (porta 8081):
```bash
cd api-gateway
mvn spring-boot:run
```

- Worker (porta 8082):
```bash
cd worker
mvn spring-boot:run
```

### 5. Testar com Postman ou cURL

#### Endpoint de criação de pagamento
```
POST http://localhost:8081/api/payments
Content-Type: application/json
```

Body:
```json
{
  "orderId": "12345",
  "amount": 250.75,
  "currency": "BRL",
  "customerId": "CUST-001"
}
```

Resposta esperada:
```
Payment queued for processing: 12345
```

O Worker deverá logar o processamento do pagamento no console.

---

## 🔮 Próximos passos de evolução

- Persistir os pagamentos em **PostgreSQL** (usando `init.sql`).
- Adicionar integração com **MongoDB** para relatórios.
- Criar endpoints de consulta no API Gateway (ex: `/api/payments/{id}`).
- Adicionar autenticação (Spring Security + JWT).
- Preparar Dockerfile para cada microsserviço.

---

## 🛠 Tecnologias

- **Spring Boot 3**
- **RabbitMQ**
- **H2 Database** (dev) / **PostgreSQL** (prod)
- **Maven Multi-Module**
- **Docker Compose**

---

👨‍💻 Desenvolvido para estudos de **arquitetura de microsserviços** e **mensageria assíncrona**.
