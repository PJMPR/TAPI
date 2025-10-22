# 🔄 Porównanie REST vs SOAP

Ten dokument przedstawia szczegółowe porównanie dwóch popularnych podejść do tworzenia interfejsów API: **REST (Representational State Transfer)** oraz **SOAP (Simple Object Access Protocol)**. Uwzględnia on definicje, kluczowe pojęcia, skróty oraz praktyczne przykłady zastosowania.

---

## 📖 1. Definicje i podstawy

### 🌐 REST (Representational State Transfer)

* ✅ Styl architektoniczny oparty na protokole **HTTP**.
* ✅ Dane przesyłane zazwyczaj w formacie **JSON** lub **XML**.
* ✅ Oparty na zasobach (**resources**) identyfikowanych przez **URI (Uniform Resource Identifier)**.
* ✅ Operacje bazują na metodach HTTP: **GET, POST, PUT, DELETE, PATCH**.

### ⚙️ SOAP (Simple Object Access Protocol)

* ✅ Protokół komunikacyjny działający głównie w oparciu o **XML**.
* ✅ Wykorzystuje **WSDL (Web Services Description Language)** do opisu usług.
* ✅ Może działać w różnych protokołach: **HTTP, SMTP, TCP**.
* ✅ Bardziej formalny, z dużym naciskiem na **standaryzację i bezpieczeństwo**.

---

## 🔑 2. Kluczowe pojęcia i skróty

| Skrót    | Rozwinięcie                                      | Opis                             |
| -------- | ------------------------------------------------ | -------------------------------- |
| **HTTP** | Hypertext Transfer Protocol                      | Protokół komunikacji w sieci Web |
| **URI**  | Uniform Resource Identifier                      | Unikalny adres zasobu            |
| **JSON** | JavaScript Object Notation                       | Lekki format wymiany danych      |
| **XML**  | Extensible Markup Language                       | Format wymiany danych w SOAP     |
| **WSDL** | Web Services Description Language                | Standard opisu usług webowych    |
| **UDDI** | Universal Description, Discovery and Integration | Rejestr usług webowych           |

---

## ⚖️ 3. Porównanie REST i SOAP

| 🏷️ Kryterium           | 🌐 REST                  | ⚙️ SOAP                              |
| ----------------------- | ------------------------ | ------------------------------------ |
| **Styl**                | Architektura             | Protokół                             |
| **Format danych**       | JSON, XML, inne          | XML                                  |
| **Prostota**            | ✔️ Prosty, lekki, szybki | ❌ Bardziej złożony, formalny         |
| **Standaryzacja**       | Mniej formalna           | Ścisłe standardy (WSDL, UDDI)        |
| **Transport**           | HTTP                     | HTTP, SMTP, TCP i inne               |
| **Bezpieczeństwo**      | SSL/TLS, OAuth           | WS-Security, wsparcie dla transakcji |
| **Skalowalność**        | Bardzo dobra             | Dobra, ale bardziej kosztowna        |
| **Typowe zastosowania** | API webowe i mobilne     | Usługi korporacyjne, bankowe, ERP    |

---

## 🛠️ 4. Praktyczne przykłady

### 🌐 REST – przykład wywołania

```http
GET https://api.example.com/users/123

Response:
{
  "id": 123,
  "name": "Jan Kowalski",
  "email": "jan.kowalski@example.com"
}
```

### ⚙️ SOAP – przykład żądania

```xml
POST /UserService HTTP/1.1
Host: api.example.com
Content-Type: text/xml; charset=utf-8

<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
  <soap:Body>
    <GetUserRequest xmlns="http://example.com/">
      <UserId>123</UserId>
    </GetUserRequest>
  </soap:Body>
</soap:Envelope>
```

📩 Response:

```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
  <soap:Body>
    <GetUserResponse xmlns="http://example.com/">
      <User>
        <Id>123</Id>
        <Name>Jan Kowalski</Name>
        <Email>jan.kowalski@example.com</Email>
      </User>
    </GetUserResponse>
  </soap:Body>
</soap:Envelope>
```

---

## 📝 5. Podsumowanie

* 🚀 **REST** – idealny dla aplikacji webowych i mobilnych: prosty, szybki, skalowalny.
* 🏢 **SOAP** – preferowany w systemach korporacyjnych i bankowych: formalny, bezpieczny, wspierający transakcje.

⚖️ Wybór zależy od **kontekstu biznesowego i technicznego** – obie technologie mają swoje miejsce w świecie API.
