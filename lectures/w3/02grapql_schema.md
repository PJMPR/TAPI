## 🧩 Etap 2 — Modele, Schema GraphQL i Szkielety Resolverów

### 🎯 Cel etapu

Celem drugiego etapu było odwzorowanie schematu GraphQL w kodzie aplikacji poprzez:

* utworzenie repozytoriów MongoDB dla encji `Product` i `Customer`,
* zaimportowanie pełnego pliku `schema.graphqls`,
* przygotowanie pustych (szkieletowych) resolverów dla zapytań i mutacji GraphQL,
* utrzymanie zgodności między danymi domenowymi a modelem GraphQL.

---

### 🗃️ Repozytoria

Repozytoria oparte o **Spring Data MongoDB** umożliwiają operacje CRUD oraz filtrowanie danych.

#### 📁 `ProductRepository.java`

```java
@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    Optional<Product> findBySourceId(Integer sourceId);
    List<Product> findByActive(Boolean active);
    List<Product> findByPriceBetween(Double min, Double max);
    List<Product> findByNameRegexIgnoreCase(String regex);
    List<Product> findByDescriptionRegexIgnoreCase(String regex);
}
```

#### 📁 `CustomerRepository.java`

```java
@Repository
public interface CustomerRepository extends MongoRepository<Customer, String> {
    Optional<Customer> findBySourceId(Integer sourceId);
}
```

> 🧠 Repozytoria zapewniają prosty dostęp do danych oraz gotowe metody do filtracji, które zostaną wykorzystane w kolejnych etapach.

---

### 🗂️ Schema GraphQL — `schema.graphqls`

W pliku `src/main/resources/graphql/schema.graphqls` zapisano pełny model domenowy GraphQL, zgodny z wcześniejszym opisem.

Najważniejsze elementy:

* Typy: `Product`, `Customer`, `Order`, `OrderItem`, `CustomerAddress`.
* Inputy: `ProductFilter`, `UpsertProductInput`, `AddOrderInput`.
* Query i Mutation — definicje punktów wejścia API.

> ⚡ Schema została poprawnie wczytana przy starcie aplikacji — co potwierdza, że konfiguracja GraphQL działa.

---

### ⚙️ Resolver Query — `QueryResolver.java`

Szkielet resolvera dla zapytań GraphQL:

```java
@Controller
@RequiredArgsConstructor
public class QueryResolver {

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    @QueryMapping
    public Product productBySourceId(@Argument Integer sourceId) { return null; }

    public record ProductPage(List<Product> items, int total) {}

    @QueryMapping
    public ProductPage products(@Argument ProductFilter filter, @Argument Integer offset, @Argument Integer limit) {
        return new ProductPage(Collections.emptyList(), 0);
    }

    @QueryMapping
    public Customer customerBySourceId(@Argument Integer sourceId) { return null; }

    @QueryMapping
    public List<Customer> customers(@Argument Integer offset, @Argument Integer limit) { return Collections.emptyList(); }
}
```

> 🔹 Te metody będą wypełnione logiką filtrowania, paginacji i pobierania danych w **Etapie 3**.

---

### ⚙️ Resolver Mutation — `MutationResolver.java`

Szkielet resolvera obsługującego modyfikacje danych:

```java
@Controller
@RequiredArgsConstructor
public class MutationResolver {

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    public record InventoryInput(Integer quantity, String lastUpdated) {}
    public record UpsertProductInput(Integer sourceId, String name, String description, Double price,
                                     Boolean active, InventoryInput inventory) {}

    public record AddOrderItemInput(Integer productSourceId, Integer quantity) {}
    public record AddOrderInput(Integer sourceId, String orderDate, String status,
                                List<AddOrderItemInput> items) {}

    @MutationMapping
    public Product upsertProduct(@Argument UpsertProductInput input) { return null; }

    @MutationMapping
    public Customer addCustomerOrder(@Argument Integer customerSourceId, @Argument AddOrderInput input) { return null; }
}
```

> 🧩 Na tym etapie resolver nie wykonuje logiki biznesowej — pełni funkcję szkicu API.

---

### 🧭 Resolver pola zagnieżdżonego — `OrderItemFieldResolver.java`

Odpowiada za dociąganie produktu (`Product`) dla pozycji zamówienia (`OrderItem`).

```java
@Controller
@RequiredArgsConstructor
public class OrderItemFieldResolver {

    private final ProductRepository productRepository;

    @SchemaMapping(typeName = "OrderItem", field = "product")
    public Product product(OrderItem item) {
        return null; // Etap 3: implementacja
    }
}
```

> Dzięki temu możliwe będzie automatyczne rozwiązywanie pola `product` w zapytaniach GraphQL.

---

### 🧠 Czym są resolvery GraphQL

Resolver to metoda odpowiedzialna za dostarczenie danych dla konkretnego pola w zapytaniu GraphQL. Każdy resolver może obsługiwać inny typ danych lub poziom zagnieżdżenia — od prostych pól po całe relacje.

W Spring GraphQL resolvery są zwykłymi komponentami Springa (`@Controller` lub `@Component`), a logika ich działania opiera się na adnotacjach:

* `@QueryMapping` – obsługuje zapytania (`type Query`).
* `@MutationMapping` – obsługuje mutacje (`type Mutation`).
* `@SchemaMapping` – obsługuje pola zagnieżdżone lub relacyjne (np. `OrderItem.product`).

> 🔹 Każde zapytanie lub mutacja w GraphQL ostatecznie trafia do odpowiedniego resolvera, który decyduje, skąd i jak pobrać dane.

---

### 📘 Adnotacje GraphQL w Spring Boot

Poniższa tabela prezentuje najczęściej używane adnotacje GraphQL w Spring Boot wraz z ich zastosowaniem:

| Adnotacja                  | Umiejscowienie       | Przeznaczenie                                    |
| -------------------------- | -------------------- | ------------------------------------------------ |
| `@Controller`              | Na klasie resolvera  | Rejestruje klasę jako komponent GraphQL.         |
| `@QueryMapping`            | Na metodzie          | Obsługuje zapytania (`type Query`).              |
| `@MutationMapping`         | Na metodzie          | Obsługuje modyfikacje danych (`type Mutation`).  |
| `@SchemaMapping`           | Na metodzie          | Rozwiązuje pola zagnieżdżone (np. relacje).      |
| `@Argument`                | Na parametrze metody | Mapuje argumenty przekazane w zapytaniu/mutacji. |
| `@RequiredArgsConstructor` | Na klasie            | Tworzy konstruktor dla pól `final` (z Lombok).   |

---

### 🧪 Testowanie schematu

GraphiQL jest dostępny pod adresem:

```
http://localhost:8080/graphiql
```

Przykładowe zapytanie testowe:

```graphql
query {
  productBySourceId(sourceId: 1) { id name }
}
```

