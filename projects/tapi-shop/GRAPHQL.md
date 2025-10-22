# 📘 Przykładowe zapytania GraphQL


## 🟢 1️⃣ pojedynczy produkt

Pobiera dane produktu po `sourceId`.

```graphql
query {
  productBySourceId(sourceId: 1) {
    id
    sourceId
    name
    price
    active
  }
}
```

📦 **Oczekiwany wynik:**

```json
{
  "data": {
    "productBySourceId": {
      "id": "66f9a5f7...",
      "sourceId": 1,
      "name": "Laptop X",
      "price": 3999.0,
      "active": true
    }
  }
}
```

---

## 🟢 2️⃣ lista klientów

Pobiera listę klientów z ograniczeniem `limit`.

```graphql
query {
  customers(offset: 0, limit: 5) {
    id
    firstName
    lastName
    email
  }
}
```

📬 **Oczekiwany wynik:**

```json
{
  "data": {
    "customers": [
      { "id": "66f...a1", "firstName": "Jan", "lastName": "Kowalski", "email": "jan.kowalski@example.com" }
    ]
  }
}
```

---

## 🟢 3️⃣ produkty aktywne

Pobiera tylko produkty, które mają `active = true`.

```graphql
query {
  products(filter: { active: true }, limit: 10) {
    total
    items {
      sourceId
      name
      price
      active
    }
  }
}
```

📊 **Opis:**

* użyto `ProductFilter`
* wynik zawiera pole `total` oraz listę `items`

---

## 🔵 4️⃣ produkty z filtrem i przedziałem cen

Wyszukuje produkty według frazy i zakresu cen.

```graphql
query {
  products(filter: { q: "lap", minPrice: 1000, maxPrice: 5000, active: true }, offset: 0, limit: 5) {
    total
    items {
      sourceId
      name
      price
      inventory {
        quantity
        lastUpdated
      }
    }
  }
}
```

📘 **Opis:**

* dynamiczne filtrowanie po nazwie (`q`),
* zawężenie zakresu ceny,
* pokazuje stan magazynowy (`inventory`).

---

## 🔵 5️⃣ klient z zamówieniami i produktami w zamówieniu

Pobiera dane klienta, jego zamówienia i szczegóły produktów w każdym zamówieniu.

```graphql
query {
  customerBySourceId(sourceId: 100) {
    firstName
    lastName
    email
    orders {
      sourceId
      orderDate
      status
      items {
        productSourceId
        quantity
        product {
          name
          price
        }
      }
    }
  }
}
```

📦 **Opis:**

* wykorzystuje resolver `OrderItem.product`
* prezentuje dane klienta z powiązanymi produktami

---

## 🔵 6️⃣ dodanie nowego zamówienia klientowi

Dodaje zamówienie (`addCustomerOrder`) z listą produktów.

```graphql
mutation {
  addCustomerOrder(customerSourceId: 100, input: {
    sourceId: 5005,
    orderDate: "2025-10-23T10:00:00Z",
    status: "new",
    items: [
      { productSourceId: 1, quantity: 1 },
      { productSourceId: 2, quantity: 2 }
    ]
  }) {
    firstName
    lastName
    orders {
      sourceId
      status
      items {
        productSourceId
        quantity
        product { name price }
      }
    }
  }
}
```

📘 **Opis:**

* Tworzy nowe zamówienie przypisane do istniejącego klienta.
* Dzięki resolverowi `OrderItem.product`, w odpowiedzi automatycznie dociągane są dane produktów.

---

### 7️⃣ Dwa produkty naraz — **aliasy + fragmenty + variables**

Pobiera dwa różne produkty w jednym zapytaniu, używa **aliasów** oraz **fragmentu** do współdzielonych pól.

**Query**

```graphql
query ($idA: Int!, $idB: Int!) {
  prodA: productBySourceId(sourceId: $idA) { ...ProductBase }
  prodB: productBySourceId(sourceId: $idB) { ...ProductBase }
}

fragment ProductBase on Product {
  sourceId
  name
  price
  active
  inventory { quantity lastUpdated }
}
```

**Variables**

```json
{ "idA": 1, "idB": 2 }
```

---

### 8️⃣ Klient z warunkowym pobieraniem pól — **@include / @skip**

Dzięki dyrektywom możesz kontrolować, które pola są zwracane — bez zmiany zapytania.

**Query**

```graphql
query ($id: Int!, $withOrders: Boolean! = true, $withInventory: Boolean! = false) {
  customerBySourceId(sourceId: $id) {
    firstName
    lastName
    email
    orders @include(if: $withOrders) {
      sourceId
      status
      items {
        quantity
        productSourceId
        product {
          name
          price
          inventory @include(if: $withInventory) { quantity lastUpdated }
        }
      }
    }
  }
}
```

**Variables**

```json
{ "id": 100, "withOrders": true, "withInventory": false }
```

---

### 9️⃣ Złożona mutacja z variables — **dodanie zamówienia** + bogata projekcja odpowiedzi

Mutacja używa **variables** i od razu zwraca zagnieżdżone dane (w tym `product` z resolvera pola).

**Query**

```graphql
mutation ($cid: Int!, $order: AddOrderInput!) {
  addCustomerOrder(customerSourceId: $cid, input: $order) {
    sourceId
    firstName
    orders {
      sourceId
      orderDate
      status
      items {
        quantity
        productSourceId
        product {
          sourceId
          name
          price
          inventory { quantity lastUpdated }
        }
      }
    }
  }
}
```

**Variables**

```json
{
  "cid": 100,
  "order": {
    "sourceId": 7001,
    "orderDate": "2025-10-23T12:00:00Z",
    "status": "new",
    "items": [
      { "productSourceId": 1, "quantity": 1 },
      { "productSourceId": 2, "quantity": 2 }
    ]
  }
}
```

## 🧠 Wskazówki do testowania

* Uruchom aplikację Spring Boot z włączonym MongoDB i seedem danych (`SeedData`).
* Otwórz GraphiQL pod `http://localhost:8080/graphiql`.
* Wklej dowolne zapytanie i wykonaj `Ctrl + Enter`.
* W przypadku mutacji możesz testować także z zakładki **Variables**.

---


