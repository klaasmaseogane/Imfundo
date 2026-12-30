
# Imfundo Database Setup

## 1. Database Technology

Imfundo uses PostgreSQL 19 as its relational database management system.

## 2. Development Database

The development database is:

- Database name: imfundo
- Host: localhost
- Port: 5432
- Username: postgres
- Password: DB_PASSWORD environment variable

The database connection is configured in:

`backend/src/main/resources/application-local.properties`

Hibernate configuration:

- ddl-auto: none
- show-sql: true

## 3. Test Database

The separate automated testing database is:

- Database name: imfundo_test
- Host: localhost
- Port: 5432
- Username: postgres
- Password: DB_PASSWORD environment variable

The database connection is configured in:

`backend/src/main/resources/application-test.properties`

Hibernate configuration:

- ddl-auto: create-drop
- show-sql: false

IMPORTANT: The imfundo_test database has not yet been created.

It must be created before running database-dependent tests with the test profile.

The test profile must never point to the development database.

## 4. Environment Variable Security

The database password is supplied through the DB_PASSWORD environment variable.

Never store actual database passwords in:
- Java source files
- Application properties
- README files
- GitHub commits

To set the password securely for the current PowerShell session:

```powershell
$secure = Read-Host -AsSecureString "Enter PostgreSQL password"
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", $secure).Password
```

The variable must be set again in a new PowerShell session.

## 5. Database Safety

The development database uses `ddl-auto=none` to prevent Hibernate from automatically changing its schema.

The test database uses `ddl-auto=create-drop`. This allows Hibernate to create and remove the test schema during testing.

Only use `create-drop` with the dedicated test database because its schema is disposable.

## 6. Current Database Status

| Database | Status |
|---|---|
| imfundo | Created |
| imfundo_test | Not yet created |

Last verified: 30 December 2026.
