# Spring MVC E-commerce Application

Complete non-Spring-Boot e-commerce web application built with Spring MVC, Hibernate/JPA, JSP, JSTL, Bootstrap, Maven, and MySQL.

## Prerequisites

- Java 8 or newer
- Eclipse IDE with Maven support
- Apache Tomcat 9.x
- MySQL 8.x

## Database Setup

1. Open MySQL Workbench or the MySQL CLI.
2. Run `database/schema.sql`.
3. Confirm the database `ecommerce_db` exists with seeded products, users, roles, carts, and categories.

Default database settings are in `src/main/resources/database.properties`:

```properties
jdbc.url=jdbc:mysql://localhost:3306/ecommerce_db?createDatabaseIfNotExist=true
jdbc.username=root
jdbc.password=root
```

Change `jdbc.username` and `jdbc.password` to match your local MySQL account. If the server log says `using password: NO`, Tomcat is still running a deployed copy where `jdbc.password` is blank.

## Eclipse Setup

1. Import the folder as an existing Maven project.
2. Let Eclipse download Maven dependencies.
3. Add Apache Tomcat 9 to the Eclipse Servers view.
4. Run the project on Tomcat.
5. Open `http://localhost:8080/spring-mvc-ecommerce/`.

## Fix Stale Tomcat Deployment

If you changed `src/main/resources/database.properties` but Tomcat still logs old credentials:

1. Stop Tomcat.
2. In Eclipse, right-click the project and choose `Maven > Update Project`.
3. Use `Project > Clean`.
4. In the Servers view, right-click Tomcat and choose `Clean`.
5. Remove the application from Tomcat, add it again, and restart.

## Sample Accounts

Both seeded accounts use password `password`.

- Admin: `admin@shopsphere.com`
- Customer: `jane@example.com`

The app also seeds categories and INR-priced products on startup if they are missing, so an existing database will receive the expanded catalog after redeploying/restarting Tomcat. Seeded products receive real HTTPS photo URLs for the main image plus front, back, and side gallery entries. Any old `/product-images/...` generated-image rows are refreshed automatically on Tomcat restart, and broken external images fall back to the local placeholder instead of showing a browser broken-image icon.

## Main URLs

- Storefront: `/home`
- Products: `/products`
- Cart: `/cart`
- Orders: `/orders`
- Admin dashboard: `/admin/dashboard`
