![Java](https://img.shields.io/badge/Java-25.0.2-blue)

## Functional Programming & Stream API Exercises ☕️
A compact Java project demonstrating modern Functional Programming, custom functional interfaces, and the Java Stream API.
Built around a Person model, this project highlights clean, expressive, and reusable code patterns.

---

## ✨ Key Features

- Custom functional interfaces (PersonRule, PersonAction)
- Rule composition (AND / OR / NOT)
- Reusable processor for filtering and applying actions
- Refactor to built‑in Predicate and Consumer
- Stream API operations:
  - Filtering, mapping, sorting, counting
  - Unique values (distinct)
  - Safe lookups with Optional
  - Declarative pipelines for clean logic

---

## 📘Exercises instructions

👉 [View Exercise instructions](Lambda_Stream_Exercises.md)

---

## 🎯 Exercise Scope

### Part 1 — Functional Programming (No Streams)
- Create and use custom functional interfaces
- Write reusable rules and actions
- Compose logic using lambdas
- Build a PersonProcessor for filtering and applying actions
- Replace custom interfaces with Java’s built‑in functional interfaces
  
### Part 2 — Stream API
- Filter active people, adults, and city‑based groups
- Map names, emails, and formatted strings
- Sort by age
- Count adults
- Extract unique cities and first letters
- Find the first matching person using findFirst()

## 🏗️ Tech Stack

* Java 25
* IntelliJ IDEA

---


## 🚀 Getting Started

```md
Run `Main.java` to start the application.
```


## 📂 Structure
```src/
 └── com.lexicon/
      ├── Person.java
      ├── PersonProcessor.java
      ├── PersonRule.java / PersonAction.java (before refactor)
      └── Main.java
```




