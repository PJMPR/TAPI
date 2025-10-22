# 📘 GraphQL — definiowanie schematu (SDL)



## 🧱 Z czego składa się schema GraphQL?

Schema to kontrakt między klientem a serwerem. Składa się z:

* **Root types**: `Query`, `Mutation`, *(opcjonalnie)* `Subscription`.
* **Object types**: np. `Product`, `Customer` — z polami, które klienci mogą odpytywać.
* **Input types**: struktury danych przekazywane do mutacji/zapytań, np. `ProductFilter`.
* **Scalars**: typy skalarne (wbudowane i własne), np. `String`, `Int`, `Float`, **custom** `DateTime`.
* **Enums**: zamknięte zbiory wartości tekstowych.
* **Interfaces** i **Unions**: polimorfizm w GraphQL.
* **Directives**: wskazówki dla klienta/serwera (np. `@deprecated`).
* **Modyfikatory typów**: listy `[]` oraz non-null `!`.

---

## 🔹 Root types: `Query`, `Mutation`, `Subscription`

To „wejścia” do API.

```graphql
type Query {
  productBySourceId(sourceId: Int!): Product
  products(filter: ProductFilter, offset: Int = 0, limit: Int = 20): ProductPage!
}

type Mutation {
  upsertProduct(input: UpsertProductInput!): Product!
}

# Opcjonalne, gdy masz WebSockety/eventy
type Subscription {
  productUpdated(sourceId: Int!): Product
}
```

**Wskazówki**

* Nazwy metod w `Query`/`Mutation` opisują **intent** (np. `addCustomerOrder`).
* Argumenty i ich typy muszą odpowiadać temu, co przyjmuje resolver.

---

## 🔷 Object types (typy obiektów)

Reprezentują dane, które można odczytać.

```graphql
type ProductInventory {
  quantity: Int
  lastUpdated: String
}

type Product {
  id: ID
  sourceId: Int!
  name: String
  description: String
  price: Float
  active: Boolean
  inventory: ProductInventory
}
```

**Dobre praktyki**

* Pola, które **zawsze** istnieją, oznacz `!` (non-null).
* Grupuj dane w pod-typy (np. `ProductInventory`).

---

## 🟢 Scalars (skalary)

**Wbudowane**: `Int`, `Float`, `String`, `Boolean`, `ID`.

**Własne** (custom): deklarujesz w schemacie i rejestrujesz po stronie serwera.

```graphql
scalar DateTime
```

> W Spring GraphQL rejestracja np. `ExtendedScalars.DateTime` przez `RuntimeWiringConfigurer`.

**Kiedy tworzyć custom scalar?**

* Gdy masz specyficzny format (np. ISO-8601 dla dat), walidację, serializację.

---

## 🟨 Enums

Zamknięty zestaw dozwolonych wartości.

```graphql
enum OrderStatus { NEW SHIPPED DELIVERED CANCELLED }

type Order {
  sourceId: Int
  orderDate: String
  status: OrderStatus
  items: [OrderItem!]!
}
```

**Plusy**: autouzupełnianie, walidacja po stronie schematu, spójność.

---

## 🟦 Input types (dla argumentów)

Używane głównie w mutacjach i złożonych filtrach.

```graphql
input ProductFilter {
  q: String
  active: Boolean
  minPrice: Float
  maxPrice: Float
}

input UpsertProductInput {
  sourceId: Int!
  name: String
  description: String
  price: Float
  active: Boolean
  inventory: InventoryInput
}

input InventoryInput {
  quantity: Int
  lastUpdated: String
}
```

**Zasady**

* Input ≠ type: `input` nie może referencjonować pól z resolverami; to „czyste dane wejściowe”.

---

## 🧩 Interfaces i Unions (polimorfizm)

**Interface** — wspólne pola, różne implementacje.

```graphql
interface Node { id: ID! }

type Product implements Node { id: ID! name: String }
```

**Union** — pole może zwrócić jeden z kilku typów.

```graphql
union SearchResult = Product | Customer
```

**Zastosowania**: wyszukiwarki, katalogi, feedy z różnymi typami.

---

## 🧰 Modyfikatory typów: listy i non-null

* `[Type]` — lista (może być pusta lub null)
* `[Type!]` — lista elementów nie-null
* `[Type!]!` — sama lista nie-null **i** elementy nie-null
* `Type!` — pojedyncza wartość nie-null

**Przykład**

```graphql
type Customer {
  orders: [Order!]!  # lista zawsze istnieje, elementy nie-null
}
```

---

## 🧭 Directives (np. `@deprecated`)

Dodają metadane/wskazówki.

```graphql
type Product {
  oldPrice: Float @deprecated(reason: "Use price instead")
  price: Float
}
```

---

## 🧾 Opisy i komentarze w schemacie

Użyj **opisów** (string potrójnie cudzysłowowych) — są widoczne w narzędziach takich jak GraphiQL/Swagger-like docs.

```graphql
"""
Proste filtrowanie/stronicowanie produktów po nazwie, aktywności i cenie.
"""
input ProductFilter { q: String, active: Boolean, minPrice: Float, maxPrice: Float }
```

Komentarze „# …” są dla autora schematu, nie pojawiają się w dokumentacji introspekcyjnej.

---

## 🧪 Przykładowy, minimalny schema (SDL)

```graphql
scalar DateTime

type Query {
  productBySourceId(sourceId: Int!): Product
  products(filter: ProductFilter, offset: Int = 0, limit: Int = 20): ProductPage!
}

type Mutation {
  upsertProduct(input: UpsertProductInput!): Product!
}

type ProductPage { items: [Product!]!, total: Int! }

type Product {
  id: ID
  sourceId: Int!
  name: String
  price: Float
  active: Boolean
  inventory: ProductInventory
}

type ProductInventory { quantity: Int, lastUpdated: String }

input ProductFilter { q: String, active: Boolean, minPrice: Float, maxPrice: Float }

input UpsertProductInput {
  sourceId: Int!, name: String, description: String, price: Float, active: Boolean, inventory: InventoryInput
}

input InventoryInput { quantity: Int, lastUpdated: String }
```

---

## 🔗 Jak schema łączy się z resolverami (Spring GraphQL)

* Metoda w Javie z `@QueryMapping`/`@MutationMapping` musi odpowiadać **nazwie pola** w schemacie.
* Argumenty metod oznaczamy `@Argument` i muszą odpowiadać nazwom w SDL.
* Pola zagnieżdżone (np. `OrderItem.product`) obsługujemy `@SchemaMapping(typeName = "OrderItem", field = "product")`.
* Custom scalary (np. `DateTime`) rejestrowane są przez `RuntimeWiringConfigurer`.

---

## 🧩 Wzorce i konwencje

* **Nazewnictwo**: camelCase dla pól (`orderDate`), PascalCase dla typów (`OrderItem`).
* **Stronicowanie**: zwracaj obiekt z `items` + `total` (lub Relay-style `Connection`).
* **Filtry**: agreguj w `input` — łatwiej rozszerzać (np. `ProductFilter`).
* **Enumy**: preferuj nad „string status” — zwiększasz spójność.
* **Opisuj** typy i pola (`""" opis """`) — pomaga w DX.

---

## 🧭 Checklist przy tworzeniu/rozszerzaniu schematu

* [ ] Czy nazwy i typy są spójne z domeną?
* [ ] Czy pola wymagane mają `!`?
* [ ] Czy listy mają poprawne `[]`/`!`?
* [ ] Czy wejścia (inputy) nie zawierają pól typów obiektowych z resolverami?
* [ ] Czy dodano opisy (`""" … """`) dla ważnych elementów?
* [ ] Czy dodano/zmieniono odpowiadające resolvery w kodzie?
* [ ] Czy zarejestrowano custom scalary, jeśli występują?

---

## 🛠️ Gdzie umieścić schema w Spring Boot

Umieść pliki w `src/main/resources/graphql/` (np. `schema.graphqls`). Spring GraphQL automatycznie je wykryje przy starcie aplikacji.

---
