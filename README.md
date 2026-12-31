# PAG Entitlement Backend

Spring Boot 3 (Java 17) backend for Pension / GPF / Loan / Grievance services.

## Modules
- Auth (OTP via NIC SMS)
- Pension (status, e-PPO via DigiLocker)
- GPF (statement, ledger)
- Loan (recovery, NDC)
- Grievance (file attachments)

## Run
```
mvn clean install
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Swagger: http://localhost:8080/swagger-ui/index.html

https://pag-entitlement-backend.onrender.com
