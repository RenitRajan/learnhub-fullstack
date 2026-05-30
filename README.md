# 📚 LearnHub

A full-stack web application that allows users to register and log in to an online learning platform, with automated email confirmation upon successful authentication.

---

## 🚀 Features

- **Landing Page** with a *Get Started* button
- **User Registration** – Create a new account
- **User Login** – Authenticate existing users
- **Email Notification** – Automatic welcome/confirmation email sent after successful registration or login
- **Persistent Storage** – User data stored in MySQL database

---

## 🛠️ Tech Stack

### Frontend
| Technology | Purpose |
|---|---|
| HTML | Page structure |
| CSS | Styling and layout |
| JavaScript | UI interactions |

### Backend
| Technology | Purpose |
|---|---|
| Java 17 | Core language |
| Spring Boot | Application framework |
| Spring MVC | Web layer / routing |
| Spring Data JPA | Database ORM |
| Spring Mail | Email notifications |
| Thymeleaf | Server-side templating |
| MySQL | Relational database |

---

## 📂 Project Structure

```
learnhub-fullstack/
├── src/
│   └── main/
│       ├── java/com/backend/
│       │   ├── controller/      # MVC Controllers
│       │   ├── model/           # Entity classes
│       │   ├── repository/      # JPA Repositories
│       │   └── service/         # Business logic
│       └── resources/
│           ├── templates/       # Thymeleaf HTML templates
│           ├── static/          # CSS, JS, images
│           └── application.properties
├── pom.xml
└── README.md
```

---

## ⚙️ Getting Started

### Prerequisites

- Java 17+
- Maven
- MySQL Server
- A Gmail account (for sending emails via Spring Mail)

### 1. Clone the Repository

```bash
git clone https://github.com/RenitRajan/learnhub-fullstack.git
cd learnhub-fullstack
```

### 2. Configure the Database

Create a MySQL database:

```sql
CREATE DATABASE learnhub;
```

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/learnhub
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update
```

### 3. Configure Email (Gmail)

Add your Gmail credentials to `application.properties`:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

> ⚠️ Use a **Gmail App Password**, not your regular Gmail password. Generate one at [myaccount.google.com/apppasswords](https://myaccount.google.com/apppasswords)

### 4. Run the Application

```bash
./mvnw spring-boot:run
```

Then open your browser and go to: `http://localhost:8080`

---

## 🔄 User Flow

```
Landing Page
    ↓
[Get Started]
    ↓
Login / Register
    ↓
Authentication Success
    ↓
📧 Email Sent to User
```

---

## 📸 Screenshots

> *(Add screenshots of your landing page, login, registration, and email here)*

---

## 🙋‍♂️ Author

**Renit Rajan**
- GitHub: [@RenitRajan](https://github.com/RenitRajan)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
