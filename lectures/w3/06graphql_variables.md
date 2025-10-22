# 📘 GraphQL Variables


## 🧩 1️⃣ Czym są variables?

Sekcja **`variables`** w konsoli GraphiQL lub Postmanie służy do przekazywania **wartości argumentów** do zapytań w sposób dynamiczny — bez modyfikacji samego zapytania.

GraphQL automatycznie łączy zapytanie z danymi z sekcji `variables` i przekazuje je do resolverów po stronie serwera.

---

## 🧱 2️⃣ Budowa zapytania z variables

Zapytania z variables mają dwie części:
1️⃣ **Definicja zmiennych** — w nagłówku zapytania (np. `($id: Int!)`)
2️⃣ **Użycie zmiennej** — w ciele zapytania (`sourceId: $id`)

### Przykład — pobranie produktu po ID

#### Query

```graphql
query ($id: Int!) {
  productBySourceId(sourceId: $id) {
    name
    price
  }
}
```

#### Variables (JSON)

```json
{
  "id": 2
}
```

➡️ GraphQL podstawi wartość `2` w miejsce `$id` i wykona zapytanie.

---

## 🧮 3️⃣ Zastosowanie w filtrach

Przekazywanie złożonych obiektów (`input`) w variables jest bardzo wygodne.

#### Query

```graphql
query ($filter: ProductFilter) {
  products(filter: $filter, offset: 0, limit: 10) {
    total
    items { name price active }
  }
}
```

#### Variables

```json
{
  "filter": {
    "q": "lap",
    "active": true,
    "minPrice": 1000
  }
}
```

> 💡 Typ `ProductFilter` musi być zdefiniowany w schemacie GraphQL (`input ProductFilter { ... }`).

---

## ⚙️ 4️⃣ Mutacje z variables

#### Query

```graphql
mutation ($input: UpsertProductInput!) {
  upsertProduct(input: $input) {
    sourceId
    name
    price
  }
}
```

#### Variables

```json
{
  "input": {
    "sourceId": 5,
    "name": "Nowy Laptop",
    "price": 4999.99,
    "active": true
  }
}
```

➡️ GraphQL zwróci dane nowo utworzonego lub zaktualizowanego produktu.

---

## 🧠 5️⃣ Dlaczego warto używać variables?

| Zaleta              | Opis                                                               |
| ------------------- | ------------------------------------------------------------------ |
| 💬 Czyste zapytania | Nie musisz edytować zapytania przy każdej zmianie wartości.        |
| 🔄 Reużywalność     | Możesz ponownie używać tego samego zapytania z różnymi danymi.     |
| 🧠 Typowanie        | GraphQL waliduje typy zmiennych zgodnie ze schematem.              |
| 🔐 Bezpieczeństwo   | Separacja zapytania od danych wejściowych (brak string injection). |
| ⚡ Integracja        | Idealne do dynamicznych UI (np. React + Apollo, Angular + URQL).   |

---

## 🧭 6️⃣ Jak wygląda request GraphQL w formacie JSON

Każdy request GraphQL (HTTP POST na `/graphql`) ma strukturę JSON:

```json
{
  "query": "query ($id: Int!) { productBySourceId(sourceId: $id) { name price } }",
  "variables": { "id": 2 }
}
```

Serwer GraphQL:
1️⃣ Parsuje zapytanie z pola `query`,
2️⃣ Wstawia wartości z `variables`,
3️⃣ Waliduje typy względem schematu,
4️⃣ Uruchamia resolver i zwraca wynik w JSON.

> 💡 Klucze `query` i `variables` są zawsze częścią tego samego JSON-a.

### Przykład — query z filtrem

```json
{
  "query": "query ($filter: ProductFilter, $limit: Int = 5) { products(filter: $filter, limit: $limit) { total items { name price } } }",
  "variables": {
    "filter": { "active": true, "minPrice": 1000 },
    "limit": 3
  }
}
```

### Przykład — mutacja z inputem

```json
{
  "query": "mutation ($input: UpsertProductInput!) { upsertProduct(input: $input) { id sourceId name price } }",
  "variables": {
    "input": {
      "sourceId": 3,
      "name": "Klawiatura B",
      "price": 199.99,
      "active": true
    }
  }
}
```

---

## 🧩 7️⃣ Dobre praktyki

* 🔸 **Zawsze używaj variables w mutacjach** — pozwala uniknąć błędów przy dużych strukturach `input`.
* 🔸 **Stosuj typowanie** — określ dokładnie typy zmiennych w nagłówku query/mutation.
* 🔸 **Używaj defaultów** — np. `($limit: Int = 10)`.
* 🔸 **Waliduj** dane wejściowe — po stronie serwera możesz dodać logikę walidacji (np. `@Validated`).

---

## 🧪 8️⃣ Przykład łączony (query + variables)

#### Query

```graphql
query ($filter: ProductFilter, $limit: Int = 5) {
  products(filter: $filter, limit: $limit) {
    total
    items { sourceId name price }
  }
}
```

#### Variables

```json
{
  "filter": { "active": true, "minPrice": 100 },
  "limit": 3
}
```

#### Wynik

```json
{
  "data": {
    "products": {
      "total": 3,
      "items": [
        { "sourceId": 1, "name": "Laptop X", "price": 3999.0 },
        { "sourceId": 2, "name": "Mysz A", "price": 99.9 },
        { "sourceId": 3, "name": "Klawiatura B", "price": 199.99 }
      ]
    }
  }
}
```

---

## ✅ TL;DR

| Element                | Opis                                                    |
| ---------------------- | ------------------------------------------------------- |
| **Variables**          | JSON z wartościami przekazywanymi do zapytania.         |
| **Definicja zmiennej** | W nagłówku query: `($id: Int!, $filter: ProductFilter)` |
| **Użycie zmiennej**    | W ciele query: `productBySourceId(sourceId: $id)`       |
| **W JSON**             | Klucz `variables` w request body obok `query`           |
| **Zalety**             | Czystszy kod, typowanie, reużywalność, bezpieczeństwo.  |

---
