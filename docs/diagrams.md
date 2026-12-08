# Architecture and interaction diagrams

## Component architecture
```mermaid
flowchart TD
  B[Browser] -->|HTTPS / HTML| C[Spring MVC Controllers]
  C --> S[SalaryService]
  S --> R[Spring Data JPA Repositories]
  R --> DB[(MySQL: Employees + Employee_Salary)]
  C --> PDF[SalarySlipService / PDFBox]
  PDF --> B
  B -->|Google OAuth 2.0| G[Google Identity]
  G --> SEC[Spring Security OAuth2]
  SEC --> AUTH[PortalOAuth2UserService]
  AUTH --> DB
  SEC --> C
```

## Salary history sequence
```mermaid
sequenceDiagram
  actor Employee
  participant Browser
  participant Google
  participant Security as Spring Security
  participant Controller as Salary Controller
  participant Service as Salary Service
  participant DB as MySQL
  Employee->>Browser: Continue with Google
  Browser->>Google: OAuth authorization
  Google-->>Security: Verified email + profile
  Security->>Service: Resolve employee identity
  Service->>DB: Find employee by email
  DB-->>Service: Employee record
  Security-->>Browser: Authenticated ROLE_USER session
  Browser->>Controller: GET /employee/salary
  Controller->>Service: history(authenticated email)
  Service->>DB: Query salary rows by employee ID
  DB-->>Controller: Own salary history
  Controller-->>Browser: Salary history page
```

## Salary slip download sequence
```mermaid
sequenceDiagram
  actor Employee
  participant Controller
  participant Service
  participant DB as MySQL
  participant PDF as PDFBox
  Employee->>Controller: GET /employee/salary/{id}/slip
  Controller->>Service: ownedRecord(email, id)
  Service->>DB: Find by salary ID AND employee ID
  alt Record belongs to employee
    DB-->>Service: Salary record
    Service-->>Controller: Authorized record
    Controller->>PDF: Generate salary slip
    PDF-->>Controller: PDF bytes
    Controller-->>Employee: application/pdf attachment
  else Missing / other employee's record
    DB-->>Service: No result
    Service-->>Controller: Not found exception
    Controller-->>Employee: Safe not-found page
  end
```
