# Library Management System

A full-stack **Java web application** for managing library inventory, book issue/return workflows, user accounts, and automated fine calculation — built using **JSP, Servlets, JDBC, MySQL, and Apache Tomcat** following **MVC & DAO** design patterns.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![JSP & Servlets](https://img.shields.io/badge/JSP%20%2F%20Servlets-007396?style=flat-square&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-00758F?style=flat-square&logo=mysql&logoColor=white)
![Apache Tomcat](https://img.shields.io/badge/Apache%20Tomcat-F8DC75?style=flat-square&logo=apachetomcat&logoColor=black)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)

> Looking for the modernized cloud version? Check out **[Digital Library Management Portal](https://github.com/Alexm02-dev/digital-library-management-portal)** (Java 21 · Spring Boot 3.3 · Spring Security 6 / JWT · React 18 + TypeScript · Docker).

---

## Key Features

- **Role-Based Access Control (RBAC):** Separate login flows and permissions for **Admin** and **Librarian / User** roles with session management.
- **Book Inventory Management:** Add, update, view, and manage **100+ book records** with structured CRUD operations.
- **Issue & Return Tracking:** Track borrowed books, due dates, and return status across transactions.
- **Automated Fine Calculation:** Automatically calculates overdue fines for late book returns.
- **MVC & DAO Architecture:** Separates UI views (JSP), request handling (Servlets), and database access (DAO/JDBC) for clean maintainability.

---

## Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Backend** | Java, JSP, Servlets, JDBC, Session Management |
| **Frontend** | HTML5, CSS3, JavaScript |
| **Database** | MySQL |
| **Build & Server** | Maven, Apache Tomcat |
| **Architecture** | MVC & DAO Design Patterns |

---

## Core Database Tables

- **`books`** — Book catalog metadata and availability
- **`users`** — Student, librarian, and admin account records
- **`requests`** — Book issue and return requests
- **`transactions`** — History of borrowed and returned items
- **`fines`** — Calculated overdue fine records

---

## Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/Alexm02-dev/Library-management-system.git
   cd Library-management-system
   ```

2. **Database setup**
   - Create a MySQL database and configure the JDBC connection credentials in the project.
   - Import the SQL schema / create the required tables.

3. **Build & deploy**
   - Build the project with Maven (`mvn clean install`) or import into Eclipse (`eclipse-workspace`).
   - Deploy the `.war` artifact to **Apache Tomcat** and open it in your browser.

---

## Author
**Alex M** — Java Full-Stack Developer  
[LinkedIn](https://www.linkedin.com/in/alex-m-it) · [GitHub](https://github.com/Alexm02-dev) · [Portfolio](https://alex-jarvis-portfolio.vercel.app)
