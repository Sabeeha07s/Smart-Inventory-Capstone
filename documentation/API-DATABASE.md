# API and logical database design
| Service | Schema | Table / main columns |
|---|---|---|
| Auth | auth_service | account: id, username unique, password_hash, role |
| User | user_service | user_profile: id, username, full_name, email, role |
| Product | product_service | product: id, sku unique, name, category, unit_price, minimum_stock; category: id, name |
| Supplier | supplier_service | supplier: id, name, email, phone, address |
| Warehouse | warehouse_service | warehouse: id, name, location, capacity |
| Inventory | inventory_service | stock: id, product_id, warehouse_id, quantity, minimum_stock (unique pair); movement: id, stock_id, direction, quantity, balance, performed_by, created_at |
| Purchase Order | purchase_order_service | purchase_order: id, supplier_id, product_id, warehouse_id, quantity, unit_price, status |
| Notification | notification_service | notification: id, message, created_at |
IDs are service-owned logical references. Hibernate creates and updates entity tables for this educational project.
## Endpoints via gateway
| Route | Methods | Role |
|---|---|---|
| /api/auth/login | POST | Public |
| /api/auth/accounts | POST | Admin |
| /api/products, /api/categories, /api/suppliers, /api/warehouses | GET, POST; PUT/DELETE /{id} | Read both roles; writes Admin |
| /api/users | GET, POST, PUT/DELETE /{id} | Admin |
| /api/inventory | GET, POST, PUT/DELETE /{id} | Read both; writes Admin |
| /api/inventory/{id}/movements | POST {direction, quantity} | Admin, Employee |
| /api/inventory/movements, /low-stock, /report, /catalog/{id} | GET | Admin, Employee |
| /api/purchase-orders | GET, POST, PUT/DELETE /{id} | Read both; writes Admin |
| /api/purchase-orders/{id}/status | POST {status} | Admin |
| /api/notifications | GET | Admin, Employee |
POST creates example records and returns IDs. Validation returns 400; missing resource 404; movement underflow or invalid order transition 409; unauthorized 401; forbidden 403.
