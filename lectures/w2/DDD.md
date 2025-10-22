# 🧭 **Domain-Driven Design (DDD) – Wprowadzenie i Kluczowe Koncepcje**

> 📚 **Opracowano na podstawie książek i artykułów:**
>
> * Eric Evans – *Domain-Driven Design: Tackling Complexity in the Heart of Software*
> * Vaughn Vernon – *Implementing Domain-Driven Design*
> * Materiały i blogi społeczności DDD Europe oraz DDD Crew
>

---

## 🧠 **Wprowadzenie do Domain-Driven Design**

**Domain-Driven Design (DDD)** to podejście do tworzenia oprogramowania, które koncentruje się na **domenie biznesowej** – czyli rzeczywistym problemie, który system ma rozwiązać.

DDD nie jest frameworkiem ani wzorcem projektowym, ale **zbiorem zasad i praktyk**, które pomagają zespołom:

* lepiej **zrozumieć domenę**,
* budować **wspólny język (Ubiquitous Language)**,
* utrzymywać **czystą i spójną architekturę aplikacji**,
* oddzielać **logikę biznesową** od infrastruktury.

> 🧩 Kluczowa idea: *Złożoność oprogramowania powinna odzwierciedlać złożoność domeny, a nie technologii.*

---

## 🗣️ **Ubiquitous Language (Wszechobecny Język)**

Jeden z najważniejszych filarów DDD.

Zespół deweloperski i eksperci domenowi powinni mówić **tym samym językiem**, unikając różnic między terminologią techniczną a biznesową.

### Przykład:

> Biznes mówi o „zamówieniu”, „kliencie”, „płatności” – więc te pojęcia powinny istnieć **bezpośrednio w kodzie**: `Order`, `Customer`, `PaymentService` itd.

💬 Ubiquitous Language:

* ułatwia komunikację,
* zmniejsza liczbę błędów wynikających z nieporozumień,
* tworzy spójny model domeny.

---

## 🧱 **Budowa Modelu Domeny**

Model domeny to **abstrakcyjny opis rzeczywistości biznesowej**, odwzorowany w kodzie.

W DDD wyróżniamy kilka kluczowych elementów:

### 🔹 **Entity (Encja)**

* Obiekt posiadający **tożsamość (ID)**.
* Reprezentuje trwały element domeny (np. `Customer`, `Invoice`).
* Warto pamiętać, że **encja domenowa** to pojęcie biznesowe – nie zawsze jest tożsama z **klasą ORM**. ORM (np. JPA/Hibernate) to technologia mapowania obiektowo-relacyjnego, która może odwzorowywać encje w tabelach bazy danych, ale **encja DDD powinna być niezależna od infrastruktury i szczegółów ORM**.

### 🔹 **Value Object (Obiekt Wartościowy)**

* Nie posiada tożsamości – jest określony przez swoje **wartości**.
* Przykład: `Money`, `Address`, `DateRange`.
* Powinien być **niemutowalny** i **porównywany przez wartości**.

### 🔹 **Aggregate (Agregat)**

* Klaster encji i obiektów wartościowych traktowany jako **jedna jednostka spójności**.
* Ma **korzeń (Aggregate Root)**, który kontroluje dostęp do pozostałych elementów.

![Aggregate Design Canvas](https://github.com/ddd-crew/aggregate-design-canvas/raw/master/resources/aggregate-design-canvas-v1.1.png)

> *Rysunek 1. Canvas projektowania agregatu (źródło: DDD Crew, CC BY 4.0)*

### 🔹 **Repository (Repozytorium)**

* Zapewnia **abstrakcję dostępu do danych domenowych**.
* Umożliwia pobieranie i zapisywanie agregatów bez znajomości szczegółów bazy danych.

```java
public interface CustomerRepository {
    Optional<Customer> findById(CustomerId id);
    void save(Customer customer);
}
```

### 🔹 **Domain Service (Serwis Domenowy)**

* Reprezentuje **logikę biznesową, która nie pasuje do pojedynczej encji**.
* Operuje na agregatach lub wartościach, ale sama nie przechowuje stanu.

### 🔹 **Factory (Fabryka)**

* Tworzy złożone obiekty domenowe (np. agregaty) zgodnie z regułami biznesowymi.

---

## 🧩 **Bounded Context (Ograniczony Kontekst)**

DDD wprowadza pojęcie **Bounded Context**, które pomaga **opanować złożoność dużych systemów**.

Każdy kontekst to **niezależny model domenowy** z własnym językiem, logiką i danymi.

![Bounded Context Canvas](https://github.com/ddd-crew/bounded-context-canvas/raw/master/resources/bounded-context-canvas-v5.jpg)

> *Rysunek 2. Canvas ograniczonego kontekstu (źródło: DDD Crew, CC BY 4.0)*

### Przykład:

* W e-commerce istnieją różne konteksty: `Billing`, `Shipping`, `Inventory`, `Catalog`.
* Każdy ma własne reguły i model danych.

💡 DDD **nie wymusza jednej wspólnej bazy danych** – zamiast tego pozwala każdemu kontekstowi mieć **autonomię**.

---

## 🔗 **Relacje między kontekstami (Context Mapping)**

Gdy różne zespoły tworzą różne konteksty, muszą się one komunikować.

### Typowe relacje:

* 🤝 *Partnership* – zespoły współpracują i synchronizują modele.
* 📤 *Customer-Supplier* – jeden kontekst zależy od drugiego.
* 🧱 *Conformist* – kontekst wtórny dostosowuje się do modelu głównego.
* 🚪 *Anticorruption Layer* – warstwa tłumacząca między różnymi modelami.

![Context Map Cheat Sheet](https://github.com/ddd-crew/context-mapping/raw/master/resources/context-map-cheat-sheet.png)

> *Rysunek 3. Cheatsheet wzorców mapy kontekstów (źródło: DDD Crew, CC BY 4.0)*

---

## ⚙️ **Warstwy aplikacji w DDD**

DDD proponuje logiczny podział kodu na warstwy:

| Warstwa                  | Odpowiedzialność                                        |
| ------------------------ | ------------------------------------------------------- |
| **Domain Layer**         | Model domeny, logika biznesowa, reguły, encje, agregaty |
| **Application Layer**    | Przypadki użycia, orkiestracja operacji domenowych      |
| **Infrastructure Layer** | Dostęp do baz danych, API, plików, e-maili itd.         |
| **Interface Layer (UI)** | Komunikacja z użytkownikiem lub innymi systemami        |

💡 Warstwa domeny jest **niezależna od frameworków i technologii**.

---

## 🧩 **Strategiczne i taktyczne wzorce DDD**

DDD dzieli się na dwa poziomy:

### 🎯 **Tactical Patterns (Taktyczne)**

To wzorce używane do modelowania domeny:

* Entities, Value Objects, Aggregates
* Repositories, Domain Services, Factories

### 🗺️ **Strategic Patterns (Strategiczne)**

Służą do modelowania organizacji systemu:

* Bounded Contexts
* Context Mapping
* Ubiquitous Language

---

## 💬 **Korzyści z DDD**

✅ Zrozumienie i odwzorowanie rzeczywistego świata biznesowego.
✅ Kod odzwierciedla pojęcia biznesowe (czytelność, komunikacja).
✅ Niezależność logiki domenowej od frameworków.
✅ Możliwość skalowania zespołów i domen (Bounded Contexts).
✅ Lepsza współpraca między deweloperami a ekspertami domenowymi.

---

## 🧠 **Podsumowanie**

DDD to nie technologia, lecz **filozofia projektowania oprogramowania wokół domeny**.
Pomaga w tworzeniu systemów, które są **spójne z biznesem**, **elastyczne** i **łatwe do rozwijania**.

> ✨ *„Model domeny jest sercem oprogramowania, a projektowanie wokół niego – drogą do zrozumienia złożoności.”*
> — Eric Evans


