Prerequisites
- JDK 17+ installed and on PATH
- Maven 3.9+ installed
- Port 8080 available
- items.json present at: src/main/resources/data/items.json

Build
mvn clean package -DskipTests

Run
java -jar target/item-comparison-api-1.0.0.jar

Swagger / OpenAPI
- Swagger UI: http://localhost:8080/docs
- OpenAPI JSON: http://localhost:8080/api-docs

Quick checks
curl "http://localhost:8080/api/v1/items?ids=1,2"
curl "http://localhost:8080/api/v1/items/compare?ids=1,2,3"

Tests
mvn test

Profiles (optional)
mvn spring-boot:run -Dspring-boot.run.profiles=dev
