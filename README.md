# Inventory API CRUD Starter

Spring Boot connects to PostgreSQL, and the inventory API reads and saves products. `Product` stores `supplierId` as a `Long`. Use this project as a starting point for adding relationships, filters, and pagination.

## Run locally

If you do not already have the project files, clone the starter:

```sh
git clone https://github.com/kalviumcommunity/sw-inventory-api-crud-starter.git
cd sw-inventory-api-crud-starter
```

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

In a second terminal, run `curl -i http://localhost:8080/api/products/2`. Expect `200` and `Blue Ball Pen (box of 50)` with `supplierId: 1`.

Run `./mvnw test` to check the Spring context against the separate test database. Do not point the test profile at a database you want to keep: it creates and drops tables.
