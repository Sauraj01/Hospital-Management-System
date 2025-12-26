# Hospital Management System

## 📌 Project Overview

This **Hospital Management System** is a backend-focused web application built to manage core hospital operations such as patients, doctors, appointments, and billing. The goal of this project is to demonstrate **real-world backend development skills** using **Java and Spring Boot**, following clean architecture and industry practices.

This is **not a toy project**. It is designed to reflect how an actual hospital system works at a basic-to-intermediate level.

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot
* **Database:** MySQL
* **ORM:** Spring Data JPA
* **Build Tool:** Maven
* **API Style:** RESTful APIs
* **IDE:** IntelliJ IDEA
* **Tools:** Postman, Git, GitHub

---

## ✨ Features

### 👤 Patient Management

* Add new patients
* Update patient details
* View patient records
* Delete patient information

### 🧑‍⚕️ Doctor Management

* Add doctors with specialization
* Update doctor availability
* View doctor list
* Remove doctors

### 📅 Appointment Management

* Book appointments
* Assign doctors to patients
* View appointment history
* Cancel appointments

### 💳 Billing (Basic)

* Generate bills for appointments
* Update bills

---

## 🧱 Project Structure

```
src/main/java
 └── com.example.hospital
     ├── controller
     ├── service
     ├── repository
     └── model

src/main/resources
 ├── application.properties
 └── static
```

---

## ⚙️ Configuration

Update your **application.properties** file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=root
spring.datasource.password=mypassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

---

## ▶️ How to Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/your-username/hospital-management-system.git
   ```

2. Open the project in **IntelliJ IDEA**

3. Create a MySQL database:

   ```sql
   CREATE DATABASE hospital_db;
   ```

4. Update database credentials in `application.properties`

5. Run the project as a **Spring Boot Application**

6. Test APIs using **Postman**

---

## 📬 API Testing

You can test APIs using Postman:

* `GET /patients`
* `POST /patients`
* `GET /doctors`
* `POST /appointments`

(Endpoints may vary based on implementation)

---

## 🚀 Future Enhancements

* Authentication & Authorization (JWT, Spring Security)
* Role-based access (Admin, Doctor, Receptionist)
* Microservices architecture
* Payment gateway integration
* Frontend using HTML/CSS or React

---

## 🎯 Purpose of This Project

This project was built to:

* Strengthen **Spring Boot & REST API** concepts
* Practice **real database relationships**
* Understand **layered architecture**
* Prepare for **Java backend interviews**

---

## 👨‍💻 Author

**Sauraj Singh**
Java Backend Developer (Spring Boot)

---

## ⭐ Note

If you are reviewing this project:

* Focus on **code structure**, not UI
* This project reflects **learning + implementation**, not production-level completeness

---

⭐ If you find this project useful, give it a star!
