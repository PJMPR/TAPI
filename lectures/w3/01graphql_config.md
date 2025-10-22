## 🚀 Inicjalizacja projektu GraphQL + MongoDB (Spring Boot)

###

---

### ⚙️ Konfiguracja projektu

#### 📦 Build system — Gradle (Groovy DSL)

Plik `build.gradle` zawiera kluczowe zależności:

```groovy
plugins {
    id 'org.springframework.boot' version '3.3.3'
    id 'io.spring.dependency-management' version '1.1.6'
    id 'java'
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-graphql'
    implementation 'org.springframework.boot:spring-boot-starter-web'
    implementation 'org.springframework.boot:spring-boot-starter-data-mongodb'
    implementation 'org.springframework.boot:spring-boot-starter-validation'
    implementation 'com.graphql-java:graphql-java-extended-scalars:21.0' 
    compileOnly 'org.projectlombok:lombok'
    annotationProcessor 'org.projectlombok:lombok'
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
}

test {
    useJUnitPlatform()
}
```

---

### 🗂️ Konfiguracja aplikacji — `application.yml`

```yaml
spring:
  application:
    name: graphql-shop
  data:
    mongodb:
      uri: mongodb://localhost:27017/graphql_shop

  graphql:
    graphiql:
      enabled: true    # UI pod /graphiql
    http:
      path: /graphql
```

> 💡 Dzięki tej konfiguracji, GraphQL endpoint dostępny jest pod `/graphql`, a GraphiQL UI pod `/graphiql`.

---

### 🧩 Rejestracja niestandardowego scalara `DateTime`

Spring GraphQL wymaga zarejestrowania typu `DateTime`, jeśli występuje w schemacie. W tym celu dodaliśmy klasę konfiguracyjną:

```java
package com.pjatk.tapi.config;

import graphql.scalars.ExtendedScalars;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.execution.RuntimeWiringConfigurer;

@Configuration
public class GraphQlConfig {

    @Bean
    public RuntimeWiringConfigurer runtimeWiringConfigurer() {
        return wiringBuilder -> wiringBuilder.scalar(ExtendedScalars.DateTime);
    }
}
```

Dzięki temu GraphQL poprawnie rozpoznaje typ `scalar DateTime` i nie wyrzuca błędu podczas startu aplikacji.

---

### 🧠 Uruchomienie aplikacji
 Otwórz w przeglądarce:

   * [http://localhost:8080/graphiql](http://localhost:8080/graphiql)

