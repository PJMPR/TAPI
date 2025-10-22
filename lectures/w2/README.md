# 🧩 **Architektura Heksagonalna, Porty i Adaptery oraz DDD (Domain-Driven Design)**

> 📚 **Opracowano na podstawie artykułu:** [Herberto Graca – Explicit Architecture: DDD, Hexagonal, Onion, Clean, CQRS – How I put it all together](https://herbertograca.com/2017/11/16/explicit-architecture-01-ddd-hexagonal-onion-clean-cqrs-how-i-put-it-all-together/)
>
> Autor niniejszego opracowania **nie rości sobie praw do treści źródłowych** – poniższy materiał stanowi jedynie streszczenie i omówienie kluczowych koncepcji w celach dydaktycznych.

---

## 🧠 Wprowadzenie

Architektura heksagonalna (ang. **Hexagonal Architecture**), znana także jako **Ports and Adapters**, została zaproponowana przez Alistaira Cockburna jako sposób na oddzielenie logiki biznesowej od szczegółów technicznych aplikacji.

![Hexagonal Architecture Concept](https://herbertograca.com/wp-content/uploads/2018/11/000-explicit-architecture-svg.png?w=1100)

> *Rysunek 1. Koncepcja architektury heksagonalnej wg A. Cockburna (źródło: H. Graca)*

Jej głównym celem jest **utrzymanie niezależności domeny (rdzenia aplikacji)** od zewnętrznych systemów takich jak bazy danych, frameworki, API czy interfejsy użytkownika.

---

## 🏗️ Fundamenty architektury heksagonalnej

![Ports and Adapters Diagram](https://herbertograca.com/wp-content/uploads/2018/11/040-explicit-architecture-svg.png?w=1100)

> *Rysunek 2. Schemat portów i adapterów (źródło: H. Graca)*

### 🔹 **Domena (Core / Business Logic)**

To serce aplikacji – kod opisujący **zasady i reguły biznesowe**. Jest całkowicie niezależny od frameworków, baz danych czy interfejsów.

**Przykładowe elementy domeny:**

* 🧱 *Encje (Entities)* – reprezentują pojęcia biznesowe (np. Klient, Faktura).
* ⚙️ *Agregaty (Aggregates)* – grupy encji zarządzane jako jedna jednostka.
* 📦 *Repozytoria (Repositories)* – abstrakcje do pobierania i zapisywania danych domenowych.
* 🎯 *Usługi domenowe (Domain Services)* – **operacje domenowe wyrażające reguły biznesowe**, które obejmują **więcej niż jedną encję/agregat** lub **nie należą naturalnie** do odpowiedzialności pojedynczej encji/obiektu wartości; zwykle **bezstanowe**, operujące na **typach domenowych** i **zlokalizowane w warstwie Domeny** (nie w warstwie aplikacyjnej).

---

### 🔹 **Porty (Ports)**

Porty definiują **interfejsy**, przez które domena komunikuje się ze światem zewnętrznym.

Są dwukierunkowe:

* **Driving Ports (Wejściowe)** – używane przez użytkowników lub zewnętrzne systemy do wywoływania logiki domenowej (np. kontroler HTTP, CLI, REST API).
* **Driven Ports (Wyjściowe)** – używane przez domenę do korzystania z usług zewnętrznych (np. baza danych, e-mail, serwisy zewnętrzne).

💡 Porty są czystymi interfejsami — **definiują zachowanie, a nie implementację**.

---

### 🔹 **Adaptery (Adapters)**

Adaptery są implementacjami portów. Ich zadaniem jest **przetłumaczenie** danych pomiędzy światem zewnętrznym a domeną.

* **Adaptery wejściowe (Driving Adapters)** – np. REST Controller, konsola CLI, GUI.
* **Adaptery wyjściowe (Driven Adapters)** – np. implementacja repozytorium, klient HTTP, integracja z zewnętrznym API.

🧩 Dzięki temu aplikacja może być łatwo testowana, rozszerzana i przenoszona między technologiami – **zmiana frameworka nie wymaga zmiany logiki domenowej**.

---

## 🧭 Warstwy powiązane z DDD i innymi stylami architektonicznymi

![Layers Overview (Explicit Architecture)](https://herbertograca.com/wp-content/uploads/2018/11/060-explicit-architecture-svg.png?w=1100)

> *Rysunek 3. Porównanie warstw w architekturach Hexagonal, Onion i Clean (źródło: H. Graca)*

Herberto Graca pokazuje, że różne podejścia do architektury – **Hexagonal, Onion, Clean Architecture, CQRS** – mają wspólną ideę: **izolowanie domeny od infrastruktury**.

| Warstwa  | Hexagonal      | Onion          | Clean Architecture | Odpowiedzialność                  |
| -------- | -------------- | -------------- | ------------------ | --------------------------------- |
| Core     | Domain         | Domain         | Entities           | Logika biznesowa, reguły domenowe |
| Ports    | Interfaces     | Use Cases      | Use Cases          | Abstrakcje wejść/wyjść            |
| Adapters | Infrastructure | Infrastructure | Interface Adapters | Implementacja portów              |

🔁 Wszystkie te podejścia promują **inwersję zależności (Dependency Inversion Principle)** – czyli odwrócenie kierunku zależności tak, by logika biznesowa nie zależała od technologii.

---

## ⚙️ Przykład przepływu

![Flow Example](https://herbertograca.com/wp-content/uploads/2018/11/010-explicit-architecture-svg.png?w=1100)

> *Rysunek 4. Przepływ danych pomiędzy portami i adapterami (źródło: H. Graca)*

1. Użytkownik wywołuje akcję przez **REST API (adapter wejściowy)**.
2. Kontroler wywołuje **port wejściowy**, który deleguje logikę do **serwisu domenowego**.
3. Serwis domenowy potrzebuje danych – korzysta więc z **portu wyjściowego (np. Repozytorium)**.
4. Port wyjściowy jest zaimplementowany przez **adapter infrastrukturalny** (np. MongoDB, PostgreSQL, inny serwis HTTP).
5. Wynik jest zwracany do użytkownika przez adapter wejściowy.

---

## 🧩 Wizualizacja

### 🔸 Struktura ogólna

```text
         +-----------------------------+
         |         UI / API Layer       |
         |   (Controllers, CLI, HTTP)   |
         +-------------+---------------+
                       |
                 Driving Ports
                       ↓
          +---------------------------+
          |         Application        |
          | (Use Cases, Domain Logic)  |
          +---------------------------+
                       ↑
                 Driven Ports
                       |
          +---------------------------+
          |       Infrastructure       |
          | (DB, Email, External APIs) |
          +---------------------------+
```

🖼️ Możesz także wykorzystać ilustracje dostępne w artykule Herberto Gracy, które doskonale obrazują relacje między warstwami i kierunki zależności.

---

## 🧩 DDD i Architektura Heksagonalna – połączenie

![DDD and Hexagonal Integration](https://herbertograca.com/wp-content/uploads/2018/11/070-explicit-architecture-svg.png?w=1100)

> *Rysunek 5. Integracja podejść DDD i Architektury Heksagonalnej (źródło: H. Graca)*

W praktyce **DDD (Domain-Driven Design)** i **Hexagonal Architecture** idealnie się uzupełniają:

* DDD dostarcza **języka i modelu domeny**, skupiając się na znaczeniu pojęć biznesowych.
* Architektura Heksagonalna dostarcza **struktury technicznej**, zapewniając, że domena jest niezależna od technologii.

👉 W rezultacie powstaje **czysta, modułowa, testowalna** aplikacja, łatwa do utrzymania i rozwijania.

---

## 🧠 Kluczowe korzyści

✅ Separacja logiki biznesowej od infrastruktury.
✅ Łatwiejsze testowanie i refaktoryzacja.
✅ Możliwość wymiany technologii bez zmian w domenie.
✅ Czysta struktura kodu i większa czytelność.
✅ Lepsza współpraca w zespołach dzięki jasnemu podziałowi odpowiedzialności.

---

## 🔗 Źródła i polecane materiały

* [Herberto Graca – Explicit Architecture Series](https://herbertograca.com/2017/11/16/explicit-architecture-01-ddd-hexagonal-onion-clean-cqrs-how-i-put-it-all-together/)
* Alistair Cockburn – *Hexagonal Architecture* (oryginalny artykuł)
* Eric Evans – *Domain-Driven Design: Tackling Complexity in the Heart of Software*
* Vaughn Vernon – *Implementing Domain-Driven Design*
* Robert C. Martin – *Clean Architecture: A Craftsman’s Guide to Software Structure and Design*

---

> ✨ *"The goal of architecture is not to make something perfect, but to make it easy to change."*
> — Herberto Graca

* Robert C. Martin – *Clean Architecture: A Craftsman’s Guide to Software Structure and Design*

---

