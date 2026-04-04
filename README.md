# microservices-ticketing-backend

🎟️ **Microservices Ticketing Backend**
A  scalable microservices ecosystem built with Java 21 and Spring Boot 4.0.5, designed for high-performance , efficient  ticket reservation and event management.

🚀 **System Architecture**
The project follows a decoupled architecture where each service handles a specific business domain:

  >  API Gateway: The single entry point utilizing Spring Cloud Gateway. It manages dynamic routing, centralized OAuth2 security, and resilience via Circuit Breakers.

> Booking Service: Orchestrates the ticket reservation lifecycle and user bookings.

> Inventory Service: Manages real-time event availability and seat stock.

> Order Service: Handles the checkout process, payment status, and order history of our service.

> Keycloak Auth Server: A centralized Identity Provider (IdP) for robust Authentication and Authorization which allow us to have a better security.

🛠️ **Tech Stack**

>Runtime & Framework: Java 21, Spring Boot framework , Spring Cloud 

>Security: Keycloak (OpenID Connect / OAuth2 / JWT).

>Messaging: Apache Kafka (Asynchronous event-driven communication).

>Resilience: Resilience4j (Circuit Breaker, Rate Limiter, Retry patterns).

>Database: MySQL with Flyway for automated database migrations.

❔**HOW TO USE IT**

`Requirements`
>java 21 JDK
>Keycloak instance running on port 8181
>Apache Kafka broker
`INSTALLATION`
```
git clone https://github.com/your-username/microservices-ticketing-backend.git 
```

`Configure Environment Variables:`
```
$env:KEYCLOAK_ADMIN="admin"
$env:KEYCLOAK_ADMIN_PASSWORD="admin"
```
`Build the project`
```
./mvnw clean install -DskipTests
```
Run Services:
Start the services in the following order:
1. Gateway 
2. Inventory 
3. Booking 
4. Order.
