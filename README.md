# Academic ERP – Employee View Salary History

An individual Academic ERP use case implementation with a React frontend and a Spring Boot REST backend.

## Technology stack

- **Frontend:** React 18, Vite, React Router, Lucide icons, CSS
- **Backend:** Java 17, Spring Boot 3.4.2, Spring MVC REST controllers
- **Authentication:** Spring Security + Google OpenID Connect OAuth 2.0, server-side session
- **Database:** MySQL 8, Spring Data JPA, Hibernate
- **PDF:** Apache PDFBox 3.0.3
- **Build:** Maven and npm

## Project structure

```text
Academic_ERP_ESD_PROJECT/
├── frontend/                 # React + Vite application
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── App.jsx
│   │   └── styles.css
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
├── backend/                  # Spring Boot REST API
│   ├── src/main/java/edu/iiitb/academic_erp/
│   └── pom.xml
├── database/
├── docs/
├── .env.example
└── README.md
```

## Prerequisites

- JDK 17
- Maven 3.9+
- Node.js 20+ and npm
- MySQL 8
- Google OAuth 2.0 Web application credentials

## Database setup

Create the database and tables using `database/create_tables.sql`. Apply `database/alter_tables.sql` if required by the schema in your database. Insert the sample employee and salary records using `database/insert_data.sql`.

The application uses `ddl-auto: validate`; it does not create or modify the schema automatically.

## Environment configuration

Copy `.env.example` to `.env` in the project root and fill in your local database and Google OAuth values. Never commit `.env`.

```env
DB_URL=jdbc:mysql://localhost:3306/academic_erp_salary?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
GOOGLE_CLIENT_ID=your_google_client_id
GOOGLE_CLIENT_SECRET=your_google_client_secret
ADMIN_EMAILS=admin@example.com
APP_FRONTEND_URL=http://localhost:5173
```

For the Google OAuth Web client, configure this authorised redirect URI:

`http://localhost:8080/login/oauth2/code/google`

Use the actual authorised institutional employee email in the `employees` table. Add administrator email addresses to `ADMIN_EMAILS` as a comma-separated list.

## Run the backend

From the project root in a terminal:

```bash
set -a
source .env
set +a
cd backend
mvn clean test
mvn spring-boot:run
```

The backend runs at `http://localhost:8080`.

## Run the React frontend

Open a second terminal from the project root:

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`.

Vite proxies `/api` and OAuth paths to the Spring Boot backend. The browser session is maintained by Spring Security. The frontend obtains a CSRF token before sending state-changing requests such as logout.

## Authentication and authorisation flow

1. The user selects **Continue with Google** in the React login page.
2. The browser is redirected to Spring Security's `/oauth2/authorization/google` endpoint.
3. Google authenticates the user and redirects to `/login/oauth2/code/google`.
4. `PortalOAuth2UserService` checks that the Google email is verified.
5. An email in `ADMIN_EMAILS` receives `ROLE_ADMIN`. Otherwise, the email must match an employee record and receives `ROLE_USER`.
6. Spring Security stores the authenticated principal in the server-side session and redirects to the React dashboard.
7. React calls the protected REST endpoints using the session cookie.

## REST API contracts

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| GET | `/api/auth/csrf` | Public | Initialise the CSRF cookie/token |
| GET | `/api/auth/me` | Authenticated | Return current user's identity and role |
| POST | `/api/auth/logout` | Authenticated + CSRF | Invalidate the session |
| GET | `/api/employee/salary` | `ROLE_USER` | Return employee profile, latest payment and salary history |
| GET | `/api/employee/salary/{id}/slip` | `ROLE_USER` | Download a PDF salary slip owned by the signed-in employee |
| GET | `/api/admin/me` | `ROLE_ADMIN` | Return administrator identity |

The salary slip endpoint checks ownership using the authenticated employee email and salary record ID. A user cannot download another employee's salary slip by changing the URL identifier.

## Main backend layers

- **Controllers:** expose REST endpoints and map entities to response DTOs.
- **Services:** `SalaryService` handles employee and salary retrieval; `SalarySlipService` generates PDF documents.
- **Repositories:** Spring Data JPA repositories access employee and salary tables.
- **Security:** OAuth2 login, verified-email checks, role assignment, route authorisation, session handling and CSRF protection.
- **Exception handling:** `GlobalExceptionHandler` returns structured JSON error responses without exposing internal stack traces.

## Notes

- React is the only application UI; Thymeleaf templates have been removed from the runtime build.
- The backend remains responsible for authentication, authorisation, database access and PDF generation.
- Keep credentials and local configuration in `.env`, which is excluded by `.gitignore`.
