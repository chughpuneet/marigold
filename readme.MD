# Marigold Coding Take-home Test

## Overview
This repository contains the solutions to the Campaign Monitor coding exercises across **Java**, **SQL**, and **JavaScript**.

The focus throughout the solutions is on:
* **Clean Code**
* **Test-Driven Development (TDD)**
* **Concurrency**
* **Maintainability**

---

## Java Solutions

* **Technologies:** Java 17, Gradle, JUnit 5, AssertJ
* **Key Design Points:**
    * **Concurrency:** The `LinkChecker` class utilizes a **fixed thread pool** to handle concurrent URL validation efficiently and safely.
    * **Architecture:** Utilities adhere to **SOLID principles** and are designed to be **immutable/static** where appropriate.
    * **Quality:** Complete **TDD coverage** is provided for all classes.

* **How to Run Tests:**
    ```bash
    ./gradlew clean test
    ```

---

## JavaScript Solutions

* **Functionality:** The core function is `groupObjectsByKey(array, key)`, which:
    * Groups objects in an array based on a specified key's value.
    * Ignores invalid inputs (e.g., nulls, non-objects).
    * Preserves **immutability** by returning a new grouped object.

* **Testing:** Jest

* **How to Run Tests:**
    ```bash
    npm install
    npm test
    ```
* **Note:** Solution & test can be found under respective resources/js directory
---

## SQL Solutions (SQL.txt)

* **Questions Addressed:**
    * **Q5:** Salespeople orders queries (finding orders with George, finding salespeople with $\ge2$ orders).
    * **Q6:** Advanced queries (3rd highest salary, roll-up for 'BigOrders', monthly order totals).

* **Tested On:** MS SQL Server

* **Note:** Solution can be found under resources/sql directory
---

## Assumptions

* **Java (Utilities):** Triangle sides and divisors must be **positive integers**.
* **Java (HTML/URL):** HTML inputs (for extraction/validation) must be **non-null/non-empty**.
* **JavaScript:** The grouping function ignores elements that are **null**, **non-objects**, or objects **missing the specified key**.

---

## Notes & Quality

* All solutions were developed following **Test-Driven Development (TDD)** principles.
* **Concurrency** in `LinkChecker` is handled safely and effectively.
* The code is designed to be **clear, maintainable,** and **production-ready**.
* All classes and utilities are **documented** and adhere to the **DRY (Don't Repeat Yourself)** principle.