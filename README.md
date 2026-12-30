# Smart Inventory and Warehouse Management System
**Wipro TalentNext Capstone — Case Study 12**  
React • Spring Boot Microservices • Spring Cloud • Spring Security • JWT • MySQL • Apache Kafka
## Problem statement
Organizations need to track products, suppliers, warehouse stock and purchasing in one system. Stock movements must not permit negative inventory. When stock reaches its minimum level, an alert should notify staff and help administrators create a purchase order.
## Features
- Admin and employee login with BCrypt-hashed passwords and one-hour signed JWT.
- Admin manages products/categories, suppliers, warehouses, user profiles, stock records and purchase orders; employees can read records and record stock inward/outward.
- Stock movements maintain a persistent movement history and reject outward quantities exceeding the available balance.
- Low-stock list, dashboard reports, purchase orders with draft/order/received/cancelled status.
- Kafka publishes low-stock and purchase order events, consumed and stored by Notification Service.
- Eureka service discovery, API Gateway, Feign catalog lookup and Resilience4J fallback.
- REST CRUD, validation, Swagger/OpenAPI, JUnit/Mockito unit tests.
## Prerequisites
Java 17+, Maven 3.9+, Node 20/22 LTS, npm, Docker and Docker Compose. Docker is needed for MySQL and Kafka. The H2 demo profile runs each business service with its own temporary database, but Kafka still requires a broker.
## Run
1. From the repository root: `docker compose up -d`.
2. Build backend: `cd backend && mvn clean package` (runs tests). Return to the repository root.
3. Set the **same local JWT_SECRET** (at least 32 bytes) in every backend terminal. For MySQL set DB_USER, DB_PASSWORD, DB_HOST and activate the mysql profile. For local coursework only, MySQL compose uses root / local-demo-password. Change demo passwords before external use.
4. Start services in separate terminals with the commands below from the root:
```bash
export JWT_SECRET="local-coursework-only-32-byte-secret-change-me"
export DB_USER=root
export DB_PASSWORD=local-demo-password
java -jar backend/eureka-server/target/eureka-server-1.0.0.jar
```
Once Eureka starts, run each of these in its own terminal with the same environment variables:
```bash
java -jar backend/auth-service/target/auth-service-1.0.0.jar --spring.profiles.active=mysql
java -jar backend/product-service/target/product-service-1.0.0.jar --spring.profiles.active=mysql
java -jar backend/supplier-service/target/supplier-service-1.0.0.jar --spring.profiles.active=mysql
java -jar backend/warehouse-service/target/warehouse-service-1.0.0.jar --spring.profiles.active=mysql
java -jar backend/inventory-service/target/inventory-service-1.0.0.jar --spring.profiles.active=mysql
java -jar backend/purchase-order-service/target/purchase-order-service-1.0.0.jar --spring.profiles.active=mysql
java -jar backend/notification-service/target/notification-service-1.0.0.jar --spring.profiles.active=mysql
java -jar backend/user-service/target/user-service-1.0.0.jar --spring.profiles.active=mysql
java -jar backend/api-gateway/target/api-gateway-1.0.0.jar
```
Or in PowerShell use `$env:JWT_SECRET="local-coursework-only-32-byte-secret-change-me"` etc. To use default H2 instead of MySQL, omit the profile flag from business services. The data resets when the services stop.
5. Frontend: `cd frontend && npm ci && npm run dev`. Open http://localhost:5173.
6. Login using the default local-only demo users: **admin / AdminDemo123!** or **employee / EmployeeDemo123!**. Override seed passwords via ADMIN_PASSWORD and EMPLOYEE_PASSWORD before first launch.
7. Eureka: http://localhost:8761. Gateway: http://localhost:8080. Swagger: http://localhost:8082/swagger-ui/index.html (similar at each business port).
## Demonstration
Import postman.json. Login as admin (the test script captures the JWT). Create a product, category, supplier and warehouse. Create stock quantity 12 with minimum 10; move OUT 3. Dashboard should show low stock at 9, and Notification Service should receive an alert. Create and order a purchase order, mark received, then record the physical receipt as a separate IN movement. Purchase order status does not automatically adjust stock, to avoid double counting. Kafka notifications are asynchronous; allow time for consumption.
Use a new database or replace the example IDs with values returned by create requests. Try unauthorized requests without a bearer token (401); employee write requests to catalog/admin endpoints should return 403. Stop Product Service and call /api/inventory/catalog/1 to demonstrate fallback. Tokens are held in memory by the frontend; a page reload requires login again.
## Documentation
- [Architecture](documentation/ARCHITECTURE.md)
- [API and DB design](documentation/API-DATABASE.md)
- [Test and demo plan](documentation/DEMO.md)
- [Validation status](VALIDATION.md)
- [Actual screenshots](screenshots/README.md)
## Scope
Coursework implementation, not production-ready. A production deployment would require HTTPS, secret management, DB migrations, durable event outbox/retry and stronger distributed referential integrity. Product/warehouse/supplier IDs are cross-service references entered explicitly; there are no cross-schema foreign keys. The user profile service is separate from authentication accounts; create accounts using the admin authenticated API /api/auth/accounts. GitHub upload and live demonstration are not included.
