## 🚀 Implementacja Resolverów i Logiki Biznesowej

### 🎯 Cel etapu

W tym etapie zaimplementowano faktyczną logikę GraphQL — resolvery dla zapytań i mutacji, filtrowanie produktów, paginację oraz operacje tworzenia i aktualizacji danych w MongoDB.

Efektem jest w pełni działające API GraphQL obsługujące operacje CRUD, zagnieżdżone pola i powiązania między dokumentami.

---

### 🧩 Zakres zmian

1. Dodano typy pomocnicze (`ProductFilter`, `ProductPage`, `MutationInputs`).
2. Zaimplementowano `ProductQueryService` z obsługą filtrów i paginacji.
3. Uzupełniono resolvery `QueryResolver` i `MutationResolver` o pełną logikę.
4. Dodano resolver pola zagnieżdżonego `OrderItem.product`.
5. Utworzono klasę `SeedData` do wypełnienia przykładowych danych.

---

### 🗃️ Typy pomocnicze

#### `ProductFilter.java`

Umożliwia filtrowanie produktów po nazwie, opisie, aktywności oraz przedziale cenowym.

```java
public record ProductFilter(String q, Boolean active, Double minPrice, Double maxPrice) {}
```

#### `ProductPage.java`

Struktura zwracająca dane ze stronicowaniem.

```java
public record ProductPage(List<Product> items, int total) {}
```

#### `MutationInputs.java`

Zawiera wszystkie rekordy odwzorowujące inputy ze schematu GraphQL (`UpsertProductInput`, `AddOrderInput`, itp.).

---

### ⚙️ Serwis zapytań — `ProductQueryService`

Serwis realizuje filtrowanie i paginację produktów przy użyciu `MongoTemplate`.

**Funkcjonalności:**

* wyszukiwanie po nazwie i opisie (regex, nieczułe na wielkość liter),
* filtrowanie po aktywności (`active`),
* filtrowanie po przedziale cen (`minPrice`, `maxPrice`),
* stronicowanie za pomocą `offset` i `limit`.

> 🧠 Dzięki separacji logiki wyszukiwania w serwisie, resolver GraphQL pozostaje czysty i łatwy w utrzymaniu.

---

### 🧭 QueryResolver

Obsługuje zapytania `productBySourceId`, `products`, `customerBySourceId` oraz `customers`.

#### Przykładowe zapytanie:

```graphql
query {
  products(filter: { q: "lap", active: true, minPrice: 1000 }, offset: 0, limit: 5) {
    total
    items { sourceId name price }
  }
}
```

> 🔹 `ProductPage` zwraca wynik z produktami oraz całkowitą liczbą rekordów (`total`).

---

### 🧮 MutationResolver

Obsługuje operacje modyfikujące dane: `upsertProduct` i `addCustomerOrder`.

#### ✅ `upsertProduct`

Tworzy nowy produkt lub aktualizuje istniejący (po `sourceId`).

```graphql
mutation {
  upsertProduct(input: {
    sourceId: 3,
    name: "Klawiatura B",
    description: "Mechaniczna",
    price: 199.99,
    active: true,
    inventory: { quantity: 50, lastUpdated: "2025-10-22T09:00:00Z" }
  }) {
    id sourceId name price active
  }
}
```

#### 🛒 `addCustomerOrder`

Dodaje nowe zamówienie do klienta po `customerSourceId`.

```graphql
mutation {
  addCustomerOrder(customerSourceId: 100, input: {
    sourceId: 5001,
    orderDate: "2025-10-22T10:00:00Z",
    status: "new",
    items: [
      { productSourceId: 1, quantity: 1 },
      { productSourceId: 2, quantity: 2 }
    ]
  }) {
    firstName lastName orders { sourceId status items { productSourceId quantity } }
  }
}
```

> 💡 Dane zamówienia są osadzane bezpośrednio w dokumencie klienta w MongoDB.

---

### 🔗 Resolver pola zagnieżdżonego — `OrderItemFieldResolver`

Dociąga produkt (`Product`) powiązany z `OrderItem` po `productSourceId`.

```java
@SchemaMapping(typeName = "OrderItem", field = "product")
public Product product(OrderItem item) {
    if (item == null || item.getProductSourceId() == null) return null;
    return productRepository.findBySourceId(item.getProductSourceId()).orElse(null);
}
```

> ⚙️ Dzięki temu GraphQL automatycznie rozwiązuje relację `OrderItem → Product` przy każdym zapytaniu.

---

### 🧪 Testy w GraphiQL

#### 🔍 Pobranie produktu

```graphql
query {
  productBySourceId(sourceId: 1) {
    id sourceId name price inventory { quantity lastUpdated }
  }
}
```

#### 📦 Lista produktów z filtrami

```graphql
query {
  products(filter: { q: "lap", minPrice: 500, active: true }, offset: 0, limit: 10) {
    total
    items { name price active }
  }
}
```

#### 🧾 Dodanie zamówienia klientowi

```graphql
mutation {
  addCustomerOrder(customerSourceId: 100, input: {
    sourceId: 5002,
    orderDate: "2025-10-22T11:00:00Z",
    status: "new",
    items: [ { productSourceId: 1, quantity: 1 } ]
  }) {
    firstName orders { sourceId status items { product { name price } } }
  }
}
```
