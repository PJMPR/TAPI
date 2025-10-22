## 🧩 Nowe zapytanie `lowStockProducts`


## 🧱 1️⃣ Aktualizacja schematu GraphQL

W pliku `src/main/resources/graphql/schema.graphqls` dodaj nową definicję w sekcji `type Query`.

### 🔹 Wersja podstawowa

```graphql
type Query {
  # Istniejące zapytania
  productBySourceId(sourceId: Int!): Product
  products(filter: ProductFilter, offset: Int = 0, limit: Int = 20): ProductPage!

  # 🆕 Nowe zapytanie — produkty z niskim stanem magazynowym
  lowStockProducts(limit: Int = 5): [Product!]!
}
```

### 🔹 Wersja rozszerzona (z progiem `threshold`)

```graphql
type Query {
  lowStockProducts(threshold: Int = 10, limit: Int = 5): [Product!]!
}
```

> 💡 Wersja rozszerzona pozwala klientowi ustalić, jaki poziom ilości (`quantity`) uznaje za niski.

---

## ⚙️ 2️⃣ Implementacja resolvera

Otwórz `QueryResolver.java` i dodaj nową metodę:

### 🔹 Wersja podstawowa

```java
@QueryMapping
public List<Product> lowStockProducts(@Argument Integer limit) {
    int lim = (limit == null ? 5 : limit);
    return productRepository.findAll().stream()
            .filter(p -> p.getInventory() != null && p.getInventory().getQuantity() != null)
            .filter(p -> p.getInventory().getQuantity() < 10) // próg stały: 10
            .limit(lim)
            .toList();
}
```

### 🔹 Wersja rozszerzona

```java
@QueryMapping
public List<Product> lowStockProducts(@Argument Integer threshold, @Argument Integer limit) {
    int th = (threshold == null ? 10 : threshold);
    int lim = (limit == null ? 5 : limit);

    return productRepository.findAll().stream()
            .filter(p -> p.getInventory() != null && p.getInventory().getQuantity() != null)
            .filter(p -> p.getInventory().getQuantity() < th)
            .limit(lim)
            .toList();
}
```

> 🧠 W tej implementacji filtracja odbywa się w pamięci aplikacji (`stream()`), ale w przyszłości można to przenieść do zapytania MongoDB dla większej wydajności.

---

## 🧪 3️⃣ Przykładowe zapytania GraphQL

### 🔍 Wersja podstawowa

```graphql
query {
  lowStockProducts(limit: 3) {
    sourceId
    name
    inventory { quantity lastUpdated }
  }
}
```

📦 Wynik przykładowy:

```json
{
  "data": {
    "lowStockProducts": [
      { "sourceId": 2, "name": "Mysz A", "inventory": { "quantity": 4, "lastUpdated": "2025-10-20T10:00:00Z" } }
    ]
  }
}
```

### ⚙️ Wersja rozszerzona z parametrem `threshold`

```graphql
query {
  lowStockProducts(threshold: 20, limit: 5) {
    sourceId
    name
    inventory { quantity }
  }
}
```

💡 Zwróci wszystkie produkty, gdzie `quantity < 20`.

---

## 🧠 Co dzieje się pod spodem

| Krok | Element                       | Rola                                                     |
| ---- | ----------------------------- | -------------------------------------------------------- |
| 1️⃣  | `schema.graphqls`             | Definiuje nowe pole `lowStockProducts` w `type Query`.   |
| 2️⃣  | `@QueryMapping`               | Mapuje zapytanie GraphQL na metodę w Javie.              |
| 3️⃣  | `@Argument`                   | Przekazuje argumenty (`limit`, `threshold`) z zapytania. |
| 4️⃣  | `productRepository.findAll()` | Pobiera dane z MongoDB.                                  |
| 5️⃣  | `stream().filter(...)`        | Filtrowanie danych po ilości (`inventory.quantity`).     |
| 6️⃣  | `limit(lim)`                  | Zwraca tylko określoną liczbę wyników.                   |

---

