# Academic ERP – Employee View Salary History

**Use Case:** 4.3 – Employee View Salary History  
**Institution:** International Institute of Information Technology Bangalore (IIIT-B)  
**Programme/Course:** M.Tech CSE – ESD  
**Student:** Gourav Sharma  
**Roll Number:** MT2026029  

> This repository implements the Employee View Salary History use case. It is an individual use-case implementation, not the complete Academic ERP platform.

## 1. Project overview

The application allows an employee to sign in using an authorized Google account, view their employee and salary information, review salary-payment history, and download a PDF salary slip for a selected payment.

### Main capabilities

- Google OAuth 2.0 sign-in.
- Role assignment for configured administrators and registered employees.
- Employee dashboard with profile and salary-payment history.
- PDF salary-slip generation and download.
- Employee-scoped salary lookup to prevent one employee from retrieving another employee's salary slip by changing a URL identifier.
- MySQL persistence through Spring Data JPA and Hibernate.
- Server-rendered pages using Thymeleaf.

## 2. Technology stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.4.2, Spring MVC |
| Security | Spring Security, Google OAuth 2.0 Client |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL 8.x |
| Frontend | Thymeleaf, HTML, CSS |
| PDF generation | Apache PDFBox 3.0.3 |
| Build and tests | Maven, JUnit 5, Spring Boot Test |

## 3. Repository structure

```text
Academic_ERP_Separated_Folders/
├── backend/                         # Spring Boot application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/edu/iiitb/academic_erp/
│   │   │   │   ├── config/           # Security and application configuration
│   │   │   │   ├── controller/       # Web controllers and exception handling
│   │   │   │   ├── entity/           # JPA entities
│   │   │   │   ├── repository/       # Spring Data repositories
│   │   │   │   ├── security/         # OAuth user service and principal
│   │   │   │   └── service/          # Salary and PDF business logic
│   │   │   └── resources/            # application.yml and backend resources
│   │   └── test/                     # Automated tests
│   └── pom.xml
├── frontend/                        # Thymeleaf views and static assets
│   ├── templates/                    # HTML templates
│   └── static/                       # CSS, JavaScript, images
├── database/                        # SQL schema, migration and demo scripts
├── docs/                            # Project report and design documentation
├── .env.example                     # Safe environment-variable template
├── .gitignore
└── README.md
```

### Frontend/backend separation

The source files are organized into separate top-level `frontend/` and `backend/` directories. The frontend is **not** a separately deployed React/Vue application: it uses Thymeleaf and is packaged as Spring Boot web resources by the Maven build. Spring Boot serves the rendered pages and static assets from the same application on port `8080`.

## 4. Prerequisites

Install the following before running the project:

- JDK 17 or later.
- Maven 3.9 or later.
- MySQL 8.x.
- A Google Cloud project with an OAuth 2.0 **Web application** client.

Check Java and Maven:

```bash
java -version
mvn -version
```

## 5. Database setup

Run commands from the repository root unless otherwise stated.

1. Create the database and tables using the standalone schema script:

   ```bash
   mysql -u root -p < database/create_tables.sql
   ```

2. Insert the supplied fictional demonstration records:

   ```bash
   mysql -u root -p academic_erp_salary < database/insert_data.sql
   ```

`insert_data.sql` contains demo records. For a normal employee demonstration, the Google account's verified email must match an employee email in the `employees` table.

**Existing ERP database warning:** `alter_tables.sql` is intended for adapting the salary table to an existing ERP employee table. Review the SQL and actual parent-table schema before running it. Do not run both schema approaches blindly against the same database.

## 6. Google OAuth configuration

In Google Cloud Console, create or use an OAuth 2.0 Client ID with application type **Web application**.

Configure the following values:

**Authorized JavaScript origin**

```text
http://localhost:8080
```

**Authorized redirect URI**

```text
http://localhost:8080/login/oauth2/code/google
```

Use the Client ID and Client Secret from that same OAuth client in the local environment file.

## 7. Environment configuration

1. From the repository root, create your private environment file:

   ```bash
   cp .env.example .env
   ```

2. Edit `.env` and set the values for your local MySQL account and Google OAuth client:

   ```dotenv
   DB_URL=jdbc:mysql://localhost:3306/academic_erp_salary?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
   DB_USERNAME=your_mysql_username
   DB_PASSWORD=your_mysql_password
   GOOGLE_CLIENT_ID=your_google_oauth_client_id
   GOOGLE_CLIENT_SECRET=your_google_oauth_client_secret
   ADMIN_EMAILS=admin@example.com
   APP_BASE_URL=http://localhost:8080
   ```

   `ADMIN_EMAILS` accepts comma-separated email addresses for configured administrators. Replace the example value with the intended administrator email(s).

3. The application does not automatically load `.env`. Export its values in the terminal before starting Maven. From the repository root:

   ```bash
   set -a
   source .env
   set +a
   ```

   Or, if your terminal is already in `backend/`:

   ```bash
   set -a
   source ../.env
   set +a
   ```

**Never commit `.env`, Google credentials, database passwords, or real employee salary data.** The `.env.example` file is a template and should contain placeholders only.

## 8. Build, test and run

From the repository root:

```bash
cd backend

# Load variables if they have not already been exported
set -a
source ../.env
set +a

# Compile and run automated tests
mvn clean test

# Start the application
mvn spring-boot:run
```

When startup succeeds, the log contains a message similar to:

```text
Started AcademicErpApplication
```

Open the application at:

```text
http://localhost:8080
```

Keep the terminal running while using the application. Stop the server with `Ctrl+C`.

## 9. Roles and access control

- **Administrator:** an email listed in `ADMIN_EMAILS` is assigned the administrator role and is directed to the admin page.
- **Registered employee:** a verified Google email that matches an employee record is associated with that employee and can access their own salary information.
- **Unregistered account:** an email that does not match an authorized employee record is rejected.

Employee salary access is scoped to the authenticated employee identity. Do not add self-service registration for salary identities; employee records should be managed through the authorized ERP/database process.

## 10. Application routes

| Route | Access | Purpose |
|---|---|---|
| `/login` | Public | Google sign-in page |
| `/home` | Authenticated | Role-based landing/redirect |
| `/employee/salary` | `ROLE_USER` | Employee profile and salary history |
| `/employee/salary/{id}/slip` | `ROLE_USER` | Download a salary slip belonging to the signed-in employee |
| `/admin` | `ROLE_ADMIN` | Administrator landing page |

## 11. Database and design documentation

The use case focuses on two related data entities:

- `Employees`: employee identity and institutional email.
- `Employee_Salary`: salary payment date, amount, description and employee foreign key.

One employee can have zero or many salary-payment records. Each salary-payment record belongs to exactly one employee.

Refer to:

- `database/create_tables.sql`
- `database/alter_tables.sql`
- `database/insert_data.sql`
- `docs/database-design.md`
- `docs/diagrams.md`
- `docs/Database_Design.pdf`
- `docs/Project_Report.pdf`

## 12. Suggested demonstration checklist

- [ ] Sign in using a Google account registered in the `employees` table.
- [ ] Confirm the employee dashboard displays the expected employee information.
- [ ] Confirm salary history displays the employee's payment records.
- [ ] Download a PDF salary slip for a selected payment and open the PDF.
- [ ] Test a registered employee with no salary records, if such a demo record is available.
- [ ] Confirm an unregistered Google account is rejected.
- [ ] Confirm an unauthenticated visitor cannot access `/employee/salary`.
- [ ] Confirm an employee cannot retrieve another employee's salary slip by changing the salary record ID in the URL.
- [ ] Confirm a configured administrator is directed to `/admin`.

## 13. GitHub and submission checklist

Before pushing the repository:

1. Ensure `.env` contains local secrets and is not staged or tracked.
2. Keep `.env.example` with placeholders only.
3. Do not include real employee data, credentials, or local database dumps.
4. Run `mvn clean test` and verify the application locally.
5. Add the final GitHub repository URL to the project report cover page, replacing any placeholder.
6. If the repository is private, grant the evaluator the required access.

Example commands from the repository root:

```bash
git init
git add .
git status
```

Inspect the staged file list carefully. If `.env` appears, stop and unstage it before committing. Then:

```bash
git commit -m "Implement Academic ERP employee salary history use case 4.3"
git branch -M main
git remote add origin https://github.com/<your-username>/<your-repository>.git
git push -u origin main
```

Replace the remote URL with your actual GitHub repository URL.

## 14. Limitations and deployment considerations

This is an academic demonstration implementation. A production deployment would require HTTPS, managed secret storage, an appropriately configured Google OAuth consent screen, institutional approval for employee identity data, database backup/retention policies, and deployment-specific security review. The included sample records are fictional; do not publish real employee salary information.
