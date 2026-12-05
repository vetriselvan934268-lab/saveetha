# EduShield AI

EduShield AI — **Powered by NEXORA** — is a React, Spring Boot, Python, and MySQL academic risk platform.

## Stack

- React + Vite + Bootstrap 5
- Spring Boot 3 + Spring Security + Spring Data JPA
- MySQL 8 / XAMPP
- FastAPI AI demonstration service
- Docker Compose

## XAMPP setup

1. Start Apache and MySQL in XAMPP.
2. Open `phpMyAdmin`, create/import `database/edushield_db.sql`, or let Spring create tables.
3. Install Java 21, Maven, Node 20+, and Python 3.11+.
4. Copy `.env.example` and set `ADMIN_PASSWORD` to a new password. Do not commit secrets.
5. Start the AI service:

```bash
cd ai-service
python -m venv .venv
.venv/Scripts/pip install -r requirements.txt
.venv/Scripts/python -m uvicorn app:app --host 0.0.0.0 --port 8000
```

6. Start Spring Boot:

```bash
cd backend
set DB_URL=jdbc:mysql://localhost:3306/edushield_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
set DB_USERNAME=root
set DB_PASSWORD=
set JWT_SECRET=replace-with-a-long-random-secret
set ADMIN_EMAIL=vetriselvan934268@gmail.com
set ADMIN_PASSWORD=replace-with-your-new-admin-password
mvn spring-boot:run
```

7. Start React:

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`. Admin: use `ADMIN_EMAIL` and `ADMIN_PASSWORD`. The supplied password should be considered exposed and must be replaced before use.

## Docker setup

```bash
set ADMIN_PASSWORD=replace-with-your-new-admin-password
set JWT_SECRET=replace-with-a-long-random-secret
set DB_ROOT_PASSWORD=replace-with-a-database-password
docker compose up --build
```

Open `http://localhost:5173`.

## API

- `POST /api/auth/login`
- `GET /api/students`
- `POST /api/students`
- `PUT /api/students/{id}`
- `DELETE /api/students/{id}`
- `GET /api/dashboard/admin`
- `POST http://localhost:8000/predict`

## ML limitation

The initial prediction endpoint uses a documented weighted demonstration formula because real historical outcome data is not supplied. It must not be interpreted as a trained medical or institutional risk model. Collect de-identified, approved training data and retrain a scikit-learn model before production decisions.
