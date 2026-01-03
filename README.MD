# J2EE Mega Project

This project combines:
1.  **Microservices**: Billing, Customer, Inventory, Order, Chat-RAG.
2.  **Infrastructure**: Config Service, Discovery Service, Gateway.
3.  **Technologies**:
    *   **Kafka**: For event-driven communication (Spring Cloud Stream).
    *   **Keycloak**: For OAuth2/JWT security (Resource Server).
    *   **Spring AI / MCP**: Model Context Protocol integration (each service exposes tools).

## Prerequisites
*   Java 21
*   Docker & Docker Compose
*   Maven

## How to Run

1.  **Start Infrastructure:**
    ```bash
    docker-compose up -d
    ```
    This starts Kafka, Zookeeper, Keycloak, and MySQL.

2.  **Start Services (Order matters):**
    *   **Config Service**
    *   **Discovery Service**
    *   **Gateway Service**
    *   **Microservices**: Billing, Customer, Inventory, Order, Chat-RAG

3.  **Configuration:**
    *   Keycloak Console: http://localhost:8080 (admin/admin)
    *   Eureka Dashboard: http://localhost:8761

## Notes
*   **Security**: All microservices are protected as Resource Servers. You need a valid JWT from Keycloak to access endpoints.
*   **MCP**: Each service exposes MCP tools (simple greetings) under `/mcp` (or default endpoint).
*   **Kafka**: Services are configured to bind to `localhost:9092`.