BankX – Banking Management System

A real-world inspired  *event-driven microservices banking system** built with Java Spring Boot for backend learning and portfolio building.

>  *Status:* WIP (Work In Progress) — pushing updates daily as I learn backend development.

---

 Features

-  User Registration & Secure Login (with BCrypt)
-  Account Creation & Balance Check
-  Fund Transfers, Deposit & Withdraw
-  Login & Transaction API with JWT authentication *(coming soon)*
-  Microservice-friendly architecture
-  Kafka-based event-driven communication *(planned)*
-  Notification & Audit services *(planned)*
-  Containerization via Docker *(coming soon)*

---

 Tech Stack

| Layer           | Tech Used                      |
|----------------|-------------------------------|
| Language        | Java 17                        |
| Framework       | Spring Boot (MVC, JPA, Web)    |
| Database        | MySQL                          |
| Security        | Spring Security, BCrypt        |
| Messaging Queue | Kafka *(upcoming)*             |
| Auth            | JWT *(upcoming)*               |
| Build Tool      | Maven                          |
| ORM             | Hibernate                      |
| Testing         | JUnit + Mockito *(WIP)*        |

---

 Project Structure (Monolith for now)
 BankX-Banking-app/
│
├── src
│ ├── main
│ │ ├── java
│ │ │ └── com.bank_bankning_app.demo
│ │ │ ├── controller
│ │ │ ├── service
│ │ │ ├── repository
│ │ │ ├── entity
│ │ │ └── config
│ │ └── resources
│ │ ├── application.properties
│
├── pom.xml
└── README.md


---

How to Run It Locally

bash
# Clone the repo
git clone https://github.com/PotdarSumit/BankX-Banking-app.git

# Go into the project directory
cd BankX-Banking-app

# Run the Spring Boot App
./mvnw spring-boot:run
