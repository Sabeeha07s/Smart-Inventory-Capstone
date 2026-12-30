# Architecture
```mermaid
flowchart TD
 U[React dashboard] --> G[Spring Cloud Gateway :8080]
 G --> A[AuthService :8081]
 G --> P[ProductService :8082]
 G --> S[SupplierService :8083]
 G --> W[WarehouseService :8084]
 G --> I[InventoryService :8085]
 G --> O[PurchaseOrderService :8086]
 G --> N[NotificationService :8087]
 G --> V[UserService :8088]
 E[Eureka :8761] -. discovery .-> G
 A & P & S & W & I & O & N & V -. register .-> E
 I -->|Feign + Circuit Breaker| P
 I -->|inventory-alerts| K[Apache Kafka]
 O -->|purchase-order-events| K
 K --> N
 A --> AD[(auth_service)]
 P --> PD[(product_service)]
 S --> SD[(supplier_service)]
 W --> WD[(warehouse_service)]
 I --> ID[(inventory_service)]
 O --> OD[(purchase_order_service)]
 N --> ND[(notification_service)]
 V --> VD[(user_service)]
```
Gateway authenticates JWT and routes by Eureka service name. Each business service separately verifies the token and enforces access roles. Separate databases are created by database/init.sql; Spring Data JPA provisions mapped tables. Kafka event consumers persist alerts. Product lookup uses a load-balanced Feign client and resilience circuit; the UI can query the inventory reports without depending on Product Service.
