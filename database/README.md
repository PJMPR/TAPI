# 📊 Wprowadzenie do bazy danych MongoDB – analiza danych

Repozytorium zawiera dane przykładowe dla kolekcji **customers** i **products**, które będą wykorzystywane w ramach laboratoriów i demo REST API (Java + Spring).

---

## 🗂️ Kolekcja: `customers`

**Struktura dokumentu:**

* `source_id` *(int)* – identyfikator biznesowy klienta
* `first_name`, `last_name`, `email` *(string)*
* `registration_date` *(string, format „YYYY-MM-DD HH:mm:ss”)*
* `address` *(subdoc)*: `street`, `city`, `zip_code`, `country`
* `orders` *(array)*:

  * `source_id` *(int)* – ID zamówienia
  * `order_date` *(string)*
  * `status` *(string: `new`, `shipped`, `delivered`, `cancelled`)*
  * `items` *(array)*:

    * `product_source_id` *(int)* – powiązanie z `products.source_id`
    * `quantity` *(int)*

**Obserwacje:**

* Część klientów nie posiada zamówień.
* Zdarzają się zamówienia z pustą listą `items`.
* Daty przechowywane są jako *string*, co utrudnia filtrowanie/sortowanie.

---

## 📦 Kolekcja: `products`

**Struktura dokumentu:**

* `source_id` *(int)* – identyfikator biznesowy produktu
* `name`, `description` *(string)*
* `price` *(number)*
* `active` *(bool)*
* `inventory` *(subdoc)*:

  * `quantity` *(int)*
  * `last_updated` *(string, ISO format „YYYY-MM-DDTHH:mm:ss”)*

**Obserwacje:**

* Wszystkie produkty mają `active: true`.
* Ilości w magazynie są zróżnicowane.
* Ceny są przykładowe (testowe).

---

## 🔗 Relacje

* `customers.orders.items.product_source_id` → **referencja** do `products.source_id`.
* `email` w `customers` może być traktowany jako unikalny.
* `source_id` pełni rolę **klucza biznesowego** (dobrze utworzyć indeks unikalny).

---

## ⚠️ Edge-case’y

1. Puste zamówienia w różnych statusach – decyzja: jak traktować w analizie?
2. Brak zgodności `product_source_id` ↔ `products.source_id` – jak obsłużyć?
4. Duże listy wyników – konieczna paginacja.
5. Walidacja ilości i statusów zamówień.

---

## 🗃️ Minimalny schemat (przykłady)

```json
// customers
{
  "source_id": 1,
  "first_name": "Brian",
  "last_name": "Miller",
  "email": "brian.miller1@example.com",
  "registration_date": "2023-06-19 06:08:48",
  "address": { "street": "...", "city": "...", "zip_code": "...", "country": "..." },
  "orders": [
    {
      "source_id": 13,
      "order_date": "2025-01-21 13:55:10",
      "status": "shipped",
      "items": [{ "product_source_id": 12, "quantity": 2 }]
    }
  ]
}
```

```json
// products
{
  "source_id": 12,
  "name": "LED Desk Lamp",
  "description": "Dimmable LED desk lamp with touch controls.",
  "price": 257.51,
  "active": true,
  "inventory": { "quantity": 60, "last_updated": "2025-05-21T00:00:00" }
}
```

---

## 🌐 Propozycje REST endpointów (Spring Boot demo)

* `GET /products` – lista produktów (filtry: `active`, cena, dostępność, wyszukiwanie tekstowe)
* `GET /products/{source_id}` – szczegóły produktu
* `GET /customers` – lista klientów (filtry: data rejestracji, kraj, nazwisko)
* `GET /customers/{source_id}` – profil klienta z historią zamówień
* `GET /customers/{source_id}/orders` – pełna historia zamówień (opcjonalny filtr po statusie)
* `GET /customers/{source_id}/orders/enriched` – historia z dołączeniem danych produktów i obliczonym `order_total`

---

