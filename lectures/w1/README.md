# 🚀 Wykład 1: Wprowadzenie do API i trendów w aplikacjach internetowych

## 🎯 Cele wykładu

* Zrozumienie roli API w architekturze nowoczesnych aplikacji
* Poznanie głównych stylów projektowania API (REST, SOAP, GraphQL, gRPC)
* Omówienie aktualnych trendów w rozwoju aplikacji internetowych

---

## 🔎 Co to jest API?

**API (Application Programming Interface)** to zestaw reguł i narzędzi, które umożliwiają komunikację między różnymi systemami, aplikacjami i usługami.

**Cechy kluczowe API:**

* 🔗 Umożliwia integrację różnych systemów
* ⚙️ Ukrywa złożoność implementacji
* 📡 Ułatwia ponowne wykorzystanie komponentów

---

## 📊 Style API – porównanie

| Styl        | Protokół   | Format danych | Zalety                                              | Wady                                       |
| ----------- | ---------- | ------------- | --------------------------------------------------- | ------------------------------------------ |
| **REST**    | HTTP       | JSON / XML    | Prosty, szeroko stosowany, dobrze wspierany         | Brak typowania, overfetching/underfetching |
| **SOAP**    | HTTP, SMTP | XML           | Standard korporacyjny, bezpieczeństwo (WS-Security) | Złożony, mniej popularny obecnie           |
| **GraphQL** | HTTP       | JSON          | Elastyczne zapytania, brak overfetchingu            | Problemy z cachingiem, bezpieczeństwem     |
| **gRPC**    | HTTP/2     | Protobuf      | Wydajny, szybki, wspiera streaming                  | Większa złożoność, trudniejszy debuging    |

> 💡 **Overfetching** – pobieranie zbyt dużej ilości danych w odpowiedzi, niż faktycznie potrzebuje klient.

> 💡 **Underfetching** – pobieranie zbyt małej ilości danych, co zmusza klienta do wykonywania dodatkowych zapytań, aby uzyskać pełną informację.

---

## 🌍 Dlaczego API są tak ważne?

* 📱 Integrują aplikacje mobilne i webowe
* ☁️ Kluczowy element w chmurze (AWS, GCP, Azure)
* 🔄 Umożliwiają integrację mikrousług
* 💸 Są podstawą ekosystemów biznesowych (np. Stripe, PayPal, Meta API)

---

## 📈 Trendy w API i aplikacjach internetowych

* **GraphQL** – coraz większa adopcja w dużych organizacjach
* **gRPC** – wykorzystywany w systemach rozproszonych o wysokiej wydajności
* **Event-driven architecture** – API jako element systemów opartych na kolejce zdarzeń
* **Serverless API** – integracja z AWS Lambda, Azure Functions
* **API Gateway & Service Mesh** – zarządzanie ruchem i bezpieczeństwem API

---


## 📚 Literatura uzupełniająca

* Amundsen, M. *RESTful Web API Patterns and Practices Cookbook* (2023)
* Buna, S. *GraphQL in Action* (2021)
* Geewax, J. *API Design Patterns* (2021)
