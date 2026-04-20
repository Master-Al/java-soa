# Quarkus Camel SOA Design Pattern

This project models a Service Oriented Architecture flow using Quarkus, SmallRye GraphQL, Apache Camel, and Cucumber BDD tests.

## Structure

- `src/main/java/com/project/si/bdd/api` - GraphQL service contract.
- `src/main/java/com/project/si/bdd/dto` - service request and response DTOs.
- `src/main/java/com/project/si/bdd/route` - Camel route that orchestrates the service flow.
- `src/main/java/com/project/si/bdd/service` - inventory, payment, shipping, and orchestration services.
- `src/main/java/com/project/si/bdd/processor` - order validation processor.
- `src/test/resources/features/order-processing.feature` - BDD feature.
- `src/test/java/com/project/si/bdd/etl/CucumberTest.java` - Quarkus Cucumber runner.
- `src/test/java/com/project/si/bdd/etl/OrderSteps.java` - BDD step definitions.

## BDD Test

Run the BDD suite:

```bash
mvn test
```

The feature validates successful order creation and service-contract rejection for invalid quantity.
