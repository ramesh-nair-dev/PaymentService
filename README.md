# 💳 Payment Service

**A Spring Boot microservice for managing payments — clean, extensible, and easy to run.**

---

## ✨ Key Features

* **Payment lifecycle management**: Create, update, and cancel payments.
* **Multiple gateways supported**: Razorpay and Stripe implemented using Strategy + Factory patterns.
* **DTO-first design**: Request/response DTOs keep APIs clean and consistent.
* **Database integration**: Works with MySQL or in-memory H2 for local testing.

---

## ⚡ Quickstart

Clone, build, and run:

```bash
git clone <this-repo>
cd payment-service
mvn spring-boot:run
```

Default port: [http://localhost:8082](http://localhost:8082)

Switch to H2 for a quick demo:

```properties
spring.datasource.url=jdbc:h2:mem:paymentdb
```

---

## 🔍 API Endpoints

**Payments**

* `POST /payments` → Create a new payment
* `GET /payments/{id}` → Fetch payment details
* `PATCH /payments/{id}` → Update payment status
* `DELETE /payments/{id}` → Cancel payment

**Payment Links**

* `POST /payments/link` → Generate a payment link

---

## 🛠️ Tech Stack

* Java 21, Spring Boot 3.5
* Spring Data JPA
* MySQL / H2
* Lombok, Maven

---

## 🧩 Architecture

* **Controller** → `PaymentController` exposes REST APIs.
* **Service** → `PaymentService` handles payment business logic.
* **Repository** → `PaymentRepository` persists `Payment` entities.
* **Payment Gateway Layer** →

  * `PaymentGateway` interface
  * `RazorpayGateway` & `StripeGateway` implementations
  * `PaymentGatewayFactory` to select gateway
* **DTOs** → e.g., `PaymentLinkGenerateRequestDTO` for link creation requests.
* **Models** → `Payment`, `PaymentStatus`, `PaymentGateway` enums.

## 👤 Author

**Ramesh Nair**

* Backend Engineer | Java | Spring Boot | System Design Enthusiast
* Focused on building **scalable, maintainable, real-world systems**.
* Passionate about **clean architecture, design patterns, and domain modeling**.

📫 Reach me at: ramesh200212@gmail.com
🌐 GitHub: https://github.com/ramesh-nair-dev

---
