# SETUP.md

Quick setup for the University Admission Management System (Java Swing + JDBC).

Prerequisites
- Java 17+
- Maven
- MySQL Server 8+

1) Clone and open the project
```bash path=null start=null
git clone <this-repo-url>
cd university-admission-management-system
```

2) Configure database
- Option A (recommended): Let the app auto-create the database/tables on first run.
- Option B: Manually create and seed using the provided schema.

Update credentials in src/main/resources/config.properties
```ini path=null start=null
# src/main/resources/config.properties
# Adjust these to your local MySQL
db.url=jdbc:mysql://localhost:3306/university_admissions?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.user=root
db.password=root
```

Manual schema load (optional)
```bash path=null start=null
# Prompts for MySQL root password, creates DB/tables/seed rows
mysql -u root -p < src/main/resources/schema.sql
```

3) Build
```bash path=null start=null
mvn -q -DskipTests package
```

4) Verify
- Launch the app (see RUN.md) and click “Test DB” on the login screen.
- If it fails: confirm MySQL is running, credentials are correct, and the URL points to localhost:3306.
