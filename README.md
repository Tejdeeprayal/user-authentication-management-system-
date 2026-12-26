# User Authentication & Management System

A full-stack API-based user authentication and management application. The project uses a separate Spring Boot REST API and React frontend with MySQL persistence.

## Features

- User registration and login using BCrypt password hashing and JWT authentication.
- Logout endpoint and client-side token removal. The API is stateless; see the security note below.
- Forgot-password and one-time password-reset token flow (30-minute expiry).
- View and update profile; change password after verifying the current password.
- Admin-only user directory with pagination, name/email search, role/status filters, and account activation/deactivation.
- Request validation, API error responses, protected endpoints, and CORS configuration.

## Technology stack

- Backend: Java 17, Spring Boot 3.4, Spring Web, Spring Security, Spring Data JPA, Bean Validation, JWT (JJWT), Maven.
- Frontend: React 18, Vite, React Router, Axios.
- Database: MySQL 8+.

## Prerequisites

Install Java 17+, Maven 3.8+, Node.js 18+, npm, and MySQL 8+.

## Database setup

Create a database (or allow the configured JDBC URL to create it):

```sql
CREATE DATABASE auth_management;
```

The default local connection is `jdbc:mysql://localhost:3306/auth_management`, username `root`, password `root`. Change these defaults for your machine using environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

JPA is configured with `ddl-auto=update` for this assignment so tables are created automatically. For production, use Flyway/Liquibase migrations and set `ddl-auto=validate`.

## Run the backend

```bash
cd backend
# Windows PowerShell example:
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
$env:JWT_SECRET="replace-with-a-long-random-secret-at-least-32-bytes"
mvn spring-boot:run
```

Backend base URL: `http://localhost:8080/api`.

## Run the frontend

Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`. If your API uses a different address, create `frontend/.env` with:

```env
VITE_API_URL=http://localhost:8080/api
```

## Make an administrator

Register a normal account through the UI, then promote it in MySQL using its email:

```sql
UPDATE users SET role = 'ADMIN' WHERE email = 'your-email@example.com';
```

Sign out and sign in again. The admin role is read from the database when a new request is authenticated. Admin API endpoints are under `/api/admin/users`.

## Password reset in local development

Submit the registered email on the Forgot Password screen. For an existing account, the backend prints a reset URL to its console and returns a `developmentResetToken` field in the response to make local testing possible. Paste the token into the reset form. In a deployed environment, remove the token from the API response and deliver the reset URL through a configured email provider. The response message is intentionally generic so the API does not reveal whether an email is registered.

## API endpoints

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register a user |
| POST | `/api/auth/login` | Public | Login; returns JWT |
| POST | `/api/auth/logout` | Authenticated | Logout acknowledgement; client discards JWT |
| POST | `/api/auth/forgot-password` | Public | Generate password-reset token |
| POST | `/api/auth/reset-password` | Public | Reset password with valid token |
| GET | `/api/profile` | Authenticated | View profile |
| PUT | `/api/profile` | Authenticated | Update profile |
| PUT | `/api/profile/change-password` | Authenticated | Change password |
| GET | `/api/admin/users` | Admin | Search/filter/paginate users |
| PATCH | `/api/admin/users/{id}/status?active=false` | Admin | Activate/deactivate account |

### Admin list query parameters

`search`, `role` (`USER` or `ADMIN`), `active` (`true` or `false`), `page` (zero-based), `size` (1–100), `sortBy` (`id`, `name`, `email`, `createdAt`), `direction` (`asc` or `desc`).

## Example API requests

Register:

```json
{"name":"Demo User","email":"demo@example.com","password":"StrongPass123","phone":"9876543210"}
```

Login:

```json
{"email":"demo@example.com","password":"StrongPass123"}
```

For protected routes, send `Authorization: Bearer <token>`.

## Security notes / before production

- Passwords are stored using BCrypt; password hashes are never returned in API responses.
- JWTs are signed and expire after 24 hours by default. The app is stateless. Logout currently removes the token from the browser; a copied JWT remains valid until expiry. For server-side revocation, add a token denylist or refresh-token rotation and revoke sessions on logout/password change.
- The development password-reset token response is for local testing only. Integrate a real email provider, remove the token from the response, add rate limiting, and consider storing only a hash of reset tokens before deployment.
- Configure HTTPS, a strong secret through environment variables, secure database credentials, stricter CORS origins, audit logging, and database migrations before production use.
- Add automated integration tests and review dependency versions before deployment.

## Project structure

```text
auth-management-system/
├── backend/
│   ├── pom.xml
│   └── src/main/java/com/example/auth/
│       ├── config/       # Spring Security and CORS
│       ├── controller/   # REST endpoints and error handling
│       ├── dto/          # Validated requests and safe responses
│       ├── entity/       # JPA entities
│       ├── repository/   # Database access
│       ├── security/     # JWT filter and service
│       └── service/      # Business logic
└── frontend/
    ├── package.json
    └── src/              # React UI and Axios API client
```
