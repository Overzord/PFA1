<div align="center">

# 🎓 PFA — Spring Boot Microservices

**End-of-year project (Projet de Fin d'Année): a JWT authentication service with role-based access, and an e-mail service that sends text and attachment e-mails.**

![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.2%20%7C%202.3-6DB33F?logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-JWT-6DB33F?logo=springsecurity&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)

</div>

---

## 📁 Projects

| Folder | What it does | Port |
|--------|--------------|------|
| [`authentification/`](authentification) | Sign-up / sign-in REST API secured with **JWT** and **role-based access control** | `8080` |
| [`EmailSend/`](EmailSend) | Web app (JSP + jQuery) that sends **plain-text** and **attachment** e-mails over SMTP | `8086` |

---

## 🔐 authentification

Stateless authentication with Spring Security and JSON Web Tokens. Users and roles are stored in MySQL with BCrypt-hashed passwords.

**Roles:** `ROLE_RH` · `ROLE_AGENT` · `ROLE_ROOT` · `ROLE_ADMINISTRATEUR`

| Method | Endpoint | Access |
|--------|----------|--------|
| `POST` | `/api/auth/signup` | Public — create an account |
| `POST` | `/api/auth/signin` | Public — returns a JWT |
| `GET`  | `/api/test/all` | Public |
| `GET`  | `/api/test/user` · `/agent` · `/rh` · `/root` · `/administrateur` | Requires a token with the matching role |

```bash
cd authentification
./mvnw spring-boot:run
```

```bash
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{"username":"jdoe","password":"secret123"}'
# → { "accessToken": "eyJhbGciOiJIUzUxMiJ9...", "tokenType": "Bearer", ... }
```

| Variable | Purpose | Default |
|----------|---------|---------|
| `DB_USERNAME` / `DB_PASSWORD` | MySQL credentials (database `desktop`) | `root` / *(empty)* |
| `JWT_SECRET` | Token signing key — **set this in any real deployment** | dev placeholder |
| `JWT_EXPIRATION_SECONDS` | Token lifetime | `86400` |

---

## ✉️ EmailSend

A small Spring MVC web app with JSP forms to send e-mails through Gmail SMTP, including file attachments (multipart upload).

```bash
cd EmailSend
export MAIL_USERNAME=you@gmail.com
export MAIL_PASSWORD=your-gmail-app-password   # a Google "App password", not your login password
./mvnw spring-boot:run
```

Open `http://localhost:8086/email-app/`.

---

## 🛠️ Tech stack

Java · Spring Boot · Spring Security · JWT (jjwt) · Spring Data JPA · Hibernate · MySQL · Spring Mail · JSP · jQuery · Maven
