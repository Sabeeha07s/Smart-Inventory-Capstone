# Demo and test plan
1. Introduce the warehouse stockout problem and architecture.
2. Log in as admin, create category/product, supplier and warehouse.
3. Add stock with 12 units and threshold 10. Record OUT 3 and verify balance 9; try OUT 100 (409).
4. Review low-stock report and Kafka notification. Create a 30-unit purchase order, transition DRAFT → ORDERED → RECEIVED; record IN 30 when the goods arrive.
5. Log in as employee: view stock, record movement; verify the employee cannot create product (403). Call a protected API with no token (401).
6. Stop product-service, invoke catalog lookup four times; verify fallback. Restart and wait for breaker recovery.
7. Show MySQL schema and Swagger pages. Use Postman collection to reproduce sample requests.
8. Run backend mvn test and frontend npm run build; inspect CI and logs. Test form required fields, number ranges and invalid email using browser.
GenAI assistance used to generate implementation and test scenarios; code review focused on validation, authorization, data consistency, and exception handling. See VALIDATION.md for actual executed checks. Live demo and viva are not represented as completed.
