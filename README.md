# 🍕 iPizza — Plataforma de Delivery em Microsserviços

Sistema completo de pedidos de pizzaria construído com **arquitetura de microsserviços**, **Backend for Frontend (BFF)**, **Service Discovery**, **API Gateway**, **segurança baseada em JWT com cookies HttpOnly** e **frontend moderno em React + TypeScript**.

---

## 🏗️ Arquitetura do Sistema

O projeto segue o padrão **Database-per-Service**, garantindo baixo acoplamento entre domínios e comunicação segura entre clientes e serviços internos.

```mermaid
flowchart LR
    Client["🌐 React SPA\n(Vite + TypeScript)"] -->|Cookie HttpOnly| BFF["🛡️ Web BFF\n(:8085)"]
    BFF -->|Bearer JWT| GW["🚪 API Gateway\n(:8080)"]
    GW <--> Eureka["🧭 Eureka Server\n(:8761)"]
    GW --> Auth["🔐 Auth Service\n(:8081)"]
    GW --> Menu["📋 Menu Service\n(:8082)"]
    GW --> Order["📦 Order Service\n(:8084)"]
    Order -->|Valida Preço & Item| Menu
    Auth --> DB1[("PostgreSQL\nipizza_auth")]
    Menu --> DB2[("PostgreSQL\nipizza_menu")]
    Order --> DB3[("PostgreSQL\nipizza_order")]
```

### Componentes e Responsabilidades

| Serviço | Porta | Responsabilidade | Banco de Dados |
| :--- | :---: | :--- | :--- |
| **`eureka-discovery-server`** | `8761` | Registro e descoberta dinâmica de instâncias dos microsserviços. | — |
| **`api-gateway`** | `8080` | Ponto único de entrada interno, roteamento dinâmico via Load Balancer (`lb://`). | — |
| **`web-bff`** | `8085` | Adapta dados para o React, gerencia sessão via cookie `HttpOnly` e injeta o JWT nas chamadas internas. | — |
| **`auth-service`** | `8081` | Cadastro, autenticação de usuários e emissão/validação de tokens JWT. | `ipizza_auth` (`5433`) |
| **`menu-service`** | `8082` | Gestão de pizzas, bebidas, tamanhos/variantes e disponibilidade de catálogo. | `ipizza_menu` (`5434`) |
| **`order-service`** | `8084` | Criação e consulta de pedidos com validação de preços em tempo real junto ao `menu-service`. | `ipizza_order` (`5435`) |
| **`frontend`** | `5173` | Interface web responsiva para navegação no cardápio, autenticação, carrinho e checkout. | — |

---

## 💡 Decisões Técnicas de Destaque

* **Segurança com BFF + HttpOnly Cookies:** O token JWT nunca fica exposto diretamente às requisições externas da borda; o `web-bff` armazena o token em cookie seguro e o converte em cabeçalho `Authorization: Bearer` ao conversar com o `api-gateway`.
* **Integridade de Preços no Checkout:** O `order-service` ignora valores enviados pelo cliente e consulta diretamente o `menu-service` (`GET /menu/variants/{id}`) para validar disponibilidade e calcular o valor oficial do pedido no backend.
* **Isolamento de Dados e Migrations:** Cada microsserviço possui sua própria instância PostgreSQL no Docker e gerencia a evolução do esquema de forma autônoma com **Flyway**.
* **Java 25 & Spring Boot 4:** Utilização de recursos modernos da plataforma Java, `RestClient` declarativo (`@HttpExchange`), Virtual Threads e Spring Security OAuth2 Resource Server.

---

## 🛠️ Stack Tecnológica

* **Backend:** Java 25, Spring Boot 4.2, Spring Cloud (Gateway, Netflix Eureka), Spring Security (JWT / OAuth2 Resource Server), Spring Data JPA, Flyway.
* **Frontend:** React 19, TypeScript, Vite, Tailwind CSS, Axios.
* **Infraestrutura & Banco:** Docker, Docker Compose, PostgreSQL 17, Maven.

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
* **Java 25+** e **Maven** instalados
* **Node.js 20+** e **npm** instalados
* **Docker** e **Docker Compose** em execução

### Subindo toda a aplicação com um comando

Na raiz do projeto, execute o script de inicialização automatizado:

```bash
chmod +x start.sh stop.sh
./start.sh
```

O script executará automaticamente:
1. Subida dos 3 bancos PostgreSQL via `docker compose`.
2. Inicialização do **Eureka Discovery Server** (`8761`).
3. Inicialização dos serviços **Auth**, **Menu**, **Order**, **API Gateway** e **Web BFF**.
4. Inicialização do **Frontend React** (`5173`).

### Acessos
* **Aplicação Web (Frontend):** [http://localhost:5173](http://localhost:5173)
* **Painel Eureka Discovery:** [http://localhost:8761](http://localhost:8761)
* **Logs dos Serviços:** Disponíveis na pasta `.logs/`

### Encerrando os serviços

```bash
./stop.sh
```

---

## 📂 Estrutura do Repositório

```text
ipizza/
├── frontend/                   # Aplicação SPA em React + TypeScript + Tailwind
├── services/
│   ├── eureka-discovery-server # Service Registry (Spring Cloud Netflix Eureka)
│   ├── api-gateway             # Roteamento e Load Balancing (Spring Cloud Gateway)
│   ├── web-bff                 # Backend for Frontend e gestão de sessão
│   ├── auth-service            # Autenticação e emissão de JWT
│   ├── menu-service            # Catálogo de produtos e variantes
│   └── order-service           # Processamento e histórico de pedidos
├── docker-compose.yml          # Orquestração dos bancos PostgreSQL isolados
├── start.sh                    # Automação de subida completa do ambiente
└── stop.sh                     # Encerramento limpo dos processos e containers
```

---

## 👨‍💻 Autor

Desenvolvido por **Renan Fonseca** — projeto focado em arquitetura distribuída, microsserviços Java/Spring e integração full-stack.
