# identity-service (Day 1)

Java 17 + Spring Boot minimal service for O&M practice.

## Build & Run

```bash
./mvnw -v || true
mvn -v
mvn clean package
mvn spring-boot:run
```

Service: http://localhost:8080  
Health:  http://localhost:8080/actuator/health

## REST Quick Test

```bash
# Create
curl -s -X POST http://localhost:8080/api/v1/identities   -H 'Content-Type: application/json'   -H 'X-Correlation-Id: demo-123'   -d '{"firstName":"Ada","lastName":"Lovelace","email":"ada@example.com"}'

# List
curl -s http://localhost:8080/api/v1/identities

# Get by ID
curl -s http://localhost:8080/api/v1/identities/{id}

# Update
curl -s -X PUT http://localhost:8080/api/v1/identities/{id}   -H 'Content-Type: application/json'   -d '{"firstName":"Ada","lastName":"L.","email":"ada@example.com"}'

# Delete
curl -i -X DELETE http://localhost:8080/api/v1/identities/{id}
```

## Notes
- Correlation ID: send `X-Correlation-Id` header; if absent, service generates one and returns it.
- Error shape is stable for clients and includes `correlationId` for support.
