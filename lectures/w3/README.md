# ⚔️ REST vs GraphQL 

## 🧩 1️⃣ Czym są REST i GraphQL?

### 🔹 REST (Representational State Transfer)

Standardowa architektura API oparta o zasoby (resources) i metody HTTP (`GET`, `POST`, `PUT`, `DELETE`).

**Przykład REST:**

```
GET /api/products/1
POST /api/orders
```

### 🔹 GraphQL

Specyfikacja API oparta na schemacie (SDL), która pozwala klientowi samodzielnie definiować strukturę danych, jakie chce otrzymać. Działa przez jedno uniwersalne endpoint:

```
POST /graphql
```

> 💡 Klient sam wybiera, które pola chce pobrać, np. `name`, `price`, `inventory.quantity`.

---

## ⚙️ 2️⃣ Kluczowe różnice REST vs GraphQL

| Cecha                    | REST                                                               | GraphQL                                                             |
| ------------------------ | ------------------------------------------------------------------ | ------------------------------------------------------------------- |
| 🔗 Endpointy             | Wiele (dla każdego zasobu osobny URL)                              | Jeden (`/graphql`)                                                  |
| 📦 Struktura danych      | Z góry ustalona przez backend                                      | Klient wybiera pola i strukturę                                     |
| ⚡ Overfetch / Underfetch | Częste (zbyt dużo lub zbyt mało danych)                            | Brak – zwracane są tylko potrzebne pola                             |
| 🔄 Zagnieżdżone relacje  | Wymagają wielu zapytań (np. `/product/1` + `/product/1/inventory`) | Jedno zapytanie zagnieżdżone (`product { inventory { quantity } }`) |
| 🧠 Typowanie             | Zależne od implementacji                                           | Wbudowane typowanie i introspekcja                                  |
| 📘 Dokumentacja          | Ręczna (Swagger, OpenAPI)                                          | Automatyczna (GraphiQL, introspection)                              |
| 🧩 Cacheowanie           | Łatwe — przez HTTP i CDN                                           | Trudniejsze — wymaga narzędzi klienta (np. Apollo cache)            |
| 🔐 Kontrola dostępu      | Per-endpoint                                                       | Per-field (bardziej szczegółowa)                                    |
| 🧮 Wersjonowanie         | `/v1/`, `/v2/` itd.                                                | Zazwyczaj zbędne — schema ewoluuje bez wersji                       |
| 📊 Streaming/Subskrypcje | Trudne (potrzebne WebSockety)                                      | Wbudowane `subscription` dla eventów                                |

---

## 💡 3️⃣ Zalety GraphQL

| ✅ Zaleta                | Opis                                                           |
| ----------------------- | -------------------------------------------------------------- |
| 🎯 Precyzyjne zapytania | Klient pobiera tylko potrzebne dane.                           |
| ⚡ Mniej zapytań HTTP    | Można pobrać dane z wielu źródeł w jednym request.             |
| 🧠 Silne typowanie      | Schemat (SDL) zapewnia walidację i podpowiedzi.                |
| 🧩 Autodokumentacja     | GraphiQL generuje dokumentację w locie.                        |
| 🔄 Brak wersjonowania   | API rozwija się ewolucyjnie.                                   |
| 💬 Zagnieżdżone dane    | Idealne dla relacji np. `Customer → Orders → Items → Product`. |

---

## ⚖️ 4️⃣ Zalety REST

| ✅ Zaleta                      | Opis                                                    |
| ----------------------------- | ------------------------------------------------------- |
| 🧰 Prostota                   | Łatwy do wdrożenia i zrozumienia.                       |
| 🌎 Powszechność               | Szerokie wsparcie w narzędziach i bibliotekach.         |
| ⚙️ Cache HTTP                 | Naturalne wsparcie przez przeglądarki i CDN.            |
| 🔒 Prostota autoryzacji       | Łatwe użycie tokenów, nagłówków itp.                    |
| 🧩 Integracja z mikrousługami | Każdy serwis może mieć własne REST API.                 |
| 📊 Stabilność                 | Idealny dla prostych CRUD API bez złożonych zależności. |

---

## 🧭 5️⃣ Kiedy wybrać GraphQL?

✅ Gdy Twoje dane są **złożone i powiązane** (np. produkt → zamówienie → klient).
✅ Gdy frontend (np. SPA, mobile) potrzebuje **precyzyjnie dobranych pól**.
✅ Gdy chcesz **zmniejszyć liczbę requestów** do serwera.
✅ Gdy planujesz **częste zmiany i ewolucję schematu**.
✅ Gdy chcesz **jedno API dla wielu klientów** (web, mobile, IoT).

**Przykłady zastosowań:**

* Sklepy e-commerce (produkty, zamówienia, klienci)
* Aplikacje mobilne z wieloma widokami
* Dashboardy i systemy raportowe

---

## 🧭 6️⃣ Kiedy pozostać przy REST?

✅ Gdy API ma **proste, płaskie dane** i CRUD jest wystarczający.
✅ Gdy potrzebujesz **łatwego cache’owania** przez HTTP/CDN.
✅ Gdy Twoi klienci nie potrzebują zagnieżdżonych zapytań.
✅ Gdy pracujesz z istniejącymi narzędziami REST (np. integracje firm trzecich).

**Przykłady zastosowań:**

* API systemów ERP, CRM, billingowych
* Usługi integracyjne i mikrousługi
* Systemy logowania, płatności, konfiguracji

---

## 🧠 7️⃣ Współistnienie REST i GraphQL

W praktyce oba podejścia często **współistnieją**:

* REST do operacji technicznych (autoryzacja, pliki, webhooki)
* GraphQL do danych domenowych i widoków aplikacji

**Przykład hybrydowy:**

```
POST /auth/login       → REST (logowanie)
GET /files/download/ID → REST (pobieranie pliku)
POST /graphql          → GraphQL (dane biznesowe)
```

---

## ⚡ 8️⃣ Podsumowanie

| Cecha               | REST            | GraphQL              |
| ------------------- | --------------- | -------------------- |
| Endpointy           | Wiele           | Jeden                |
| Elastyczność danych | Niska           | Wysoka               |
| Overfetching        | Tak             | Nie                  |
| Cache HTTP          | Łatwe           | Trudne               |
| Dokumentacja        | Swagger/OpenAPI | Wbudowana (GraphiQL) |
| Typowanie           | Opcjonalne      | Wymuszone            |
| Wersjonowanie       | Tak             | Niepotrzebne         |
| Krzywa nauki        | Niska           | Wyższa               |

---

## 🧭 Rekomendacja praktyczna

| Sytuacja                | Rekomendacja         |
| ----------------------- | -------------------- |
| Prosty backend CRUD     | 🟢 REST              |
| Złożone relacje danych  | 🔵 GraphQL           |
| Aplikacja mobilna       | 🔵 GraphQL           |
| API dla wielu klientów  | 🔵 GraphQL           |
| Integracje B2B / legacy | 🟢 REST              |
| Mikrousługi             | 🟢 REST lub mieszane |

---
