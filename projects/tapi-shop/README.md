# 🛠️ Spring REST + MongoDB Demo

Projekt demonstracyjny aplikacji **Spring Boot 3 + MongoDB**, przygotowany do pracy z przykładowymi kolekcjami `customers` oraz `products`.
Zawiera REST API z dokumentacją Swagger (OpenAPI).

---

## 📦 Wymagania

* **Java 17+**
* **Maven lub Gradle** (w repo konfiguracja jest przygotowana w Gradle)
* **MongoDB** (lokalnie lub w Dockerze)
* Opcjonalnie: **Docker Compose** do szybkiego uruchomienia bazy

---

## ⚙️ Uruchomienie

### 1. Baza danych

Uruchom MongoDB lokalnie lub przez Dockera:

```bash
docker run -d --name mongo \
  -p 27017:27017 \
  -e MONGO_INITDB_ROOT_USERNAME=admin \
  -e MONGO_INITDB_ROOT_PASSWORD=admin \
  mongo:7
```

Załaduj przykładowe dane:

```bash
mongosh -u admin -p admin --authenticationDatabase admin < mongo_inserts.js
```

### 2. Konfiguracja aplikacji

Edytuj plik `src/main/resources/application.yml` i uzupełnij dane logowania:

```yaml
spring:
  data:
    mongodb:
      uri: mongodb://admin:admin@localhost:27017/admin?authSource=admin
```

### 3. Uruchomienie aplikacji

Gradle:

```bash
./gradlew bootRun
```

Maven:

```bash
./mvnw spring-boot:run
```

---

## 🌐 Endpointy REST

### Produkty

* `GET /products` – lista produktów (z paginacją)
* `GET /products/{sourceId}` – szczegóły produktu

### Klienci

* `GET /customers` – lista klientów (opcjonalny filtr `lastName`)
* `GET /customers/{sourceId}` – szczegóły klienta
* `GET /customers/{sourceId}/orders` – lista zamówień klienta (opcjonalny filtr `status`)
* `GET /customers/{sourceId}/orders/enriched` – zamówienia z dołączonymi danymi produktów i kwotą `order_total`

---

## 📖 Dokumentacja API (Swagger / OpenAPI)

Po uruchomieniu aplikacji:

* Swagger UI: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
* OpenAPI JSON: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)
* OpenAPI YAML: [http://localhost:8080/v3/api-docs.yaml](http://localhost:8080/v3/api-docs.yaml)

---

## 🗃️ Struktura projektu

```
spring-rest-mongo-demo/
├─ src/main/java/com/example/demo/
│  ├─ DemoApplication.java
│  ├─ config/          # konfiguracja MongoDB
│  ├─ domain/          # encje domenowe (Customer, Product, Order, itp.)
│  ├─ dto/             # klasy DTO
│  ├─ repo/            # repozytoria MongoDB
│  ├─ service/         # logika biznesowa
│  └─ web/             # kontrolery REST
└─ src/main/resources/
   └─ application.yml
```

---

## 🧪 Testowanie

Przykładowe zapytania `curl`:

```bash
# Lista produktów
curl http://localhost:8080/products

# Szczegóły produktu
curl http://localhost:8080/products/1

# Lista klientów
curl http://localhost:8080/customers

# Historia zamówień klienta
curl http://localhost:8080/customers/1/orders

# Historia wzbogacona
curl http://localhost:8080/customers/1/orders/enriched
```

---

## ✅ Do zrobienia

* [ ] Obsługa błędów przez `@ControllerAdvice`
* [ ] Konwersja dat ze stringów do `LocalDateTime`
* [ ] Filtrowanie produktów (cena, aktywność, dostępność)
* [ ] Testy kontraktowe i kolekcja Postmana
