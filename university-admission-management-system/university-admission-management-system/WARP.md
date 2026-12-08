# WARP.md

This file provides guidance to WARP (warp.dev) when working with code in this repository.

Project overview
- Java 17 desktop app using Swing + JDBC (MySQL). Built with Maven; no Spring Boot. Modules map to user roles (Visitor, Applicant, Student, Advisor, Admission Staff, Faculty Committee).

Common commands
- Build (fat JAR, skip tests):
```bash path=null start=null
mvn -q -DskipTests package
```
- Build with tests:
```bash path=null start=null
mvn -q clean package
```
- Run the app (after package):
```bash path=null start=null
java -jar target/university-admission-management-system-0.1.0-SNAPSHOT-jar-with-dependencies.jar
```
- Run tests:
```bash path=null start=null
mvn -q test
```
- Run a single test (class or method):
```bash path=null start=null
# Class
mvn -q -Dtest=SomeTest test
# Single method
mvn -q -Dtest=SomeTest#someMethod test
```
- Clean build artifacts:
```bash path=null start=null
mvn -q clean
```
- Database: load schema/seed locally (adjust credentials as needed):
```bash path=null start=null
mysql -u root -p < src/main/resources/schema.sql
```

Architecture and structure (big picture)
- Entry point: `com.university.admissions.ApplicationMain` boots Swing UI on EDT and opens `LoginFrame`.
- UI layer (`com.university.admissions.ui.*`): Thin Swing frames per module (Login, Dashboard, Visitor/Applicant/Student/Advisor/Staff/Committee). Navigation occurs from `MainDashboard` to module frames.
- Service layer (`com.university.admissions.service.*`): Business operations that talk to the DB (e.g., `AuthService` for credential/role check). Intended place for future domain logic; keeps UI decoupled from persistence.
- DB access (`com.university.admissions.db.DB`): Central JDBC connection factory. Loads credentials from classpath `src/main/resources/config.properties` and exposes `getConnection()`/`testConnection()`.
- Resources (`src/main/resources`):
  - `config.properties` holds `db.url`, `db.user`, `db.password` used by `DB`.
  - `schema.sql` creates core tables (users, applicants, applications, payments, advisors, staff, committees, interviews, students, classes, registrations) and seeds a demo user.
- Build packaging: Maven Assembly Plugin creates an executable “jar-with-dependencies” during `package` with `ApplicationMain` as `Main-Class`.
- IDE: VS Code launch config at `.vscode/launch.json` launches `ApplicationMain` directly.

Testing
- JUnit 5 is declared; no test sources are present yet. Use the single-test command above once tests are added under `src/test/java`.

Notes
- Linting/static analysis is not configured in `pom.xml` (e.g., Checkstyle/SpotBugs not present).
- Credentials are read from `config.properties`; ensure it matches your local MySQL before running.
