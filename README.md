# LU17 Inventory Starter

Start where LU16 ends: Spring Boot connects to PostgreSQL, and the inventory API reads and saves products. `Product` still stores `supplierId` as a `Long`. Add relationships, derived queries, pagination, and DTO changes during LU17.

## Run in GitHub Codespaces

1. On GitHub, select **Code → Codespaces → Create codespace on main**. Wait for the workspace setup and its Maven test to finish.
2. In the workspace terminal, run `./mvnw spring-boot:run`.
3. Open a second terminal and run `curl -i http://localhost:8080/api/products/2`. Expect `200` and a product named `Blue Ball Pen (box of 50)` with `supplierId: 1`.
4. Edit the Java files as you follow LU17. Stop the app with Ctrl+C and rerun it after changes. PostgreSQL stays running and keeps your rows across app restarts.

Codespaces requires a GitHub account and available usage quota. Keep the forwarded port private. The container supplies disposable development credentials and initializes six products. The test profile uses a separate `inventory_test` database.

## Run locally without Codespaces

Install Java 21 and PostgreSQL. Start PostgreSQL, then create two fresh databases owned by the role you will use for the app:

```sh
createdb -U postgres inventory
createdb -U postgres inventory_test
psql -v ON_ERROR_STOP=1 -U postgres -d inventory -f schema.sql
export DB_USER=postgres
read -r -s DB_PASSWORD
export DB_PASSWORD
./mvnw spring-boot:run
```

After `read`, type your local PostgreSQL password and press Enter; characters do not echo. Replace `postgres` with your database role if needed. Do not run the seed script over a database that already has those tables. On Windows, set `DB_USER` and `DB_PASSWORD` in your IDE run configuration or shell, and use `mvnw.cmd`.

Run `./mvnw test` to check the Spring context against the separate test database. Do not point the test profile at a database you want to keep: it creates and drops tables.
