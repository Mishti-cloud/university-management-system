# University Admission Management System (Swing + JDBC)

Java 17 desktop application built with Swing and JDBC (MySQL). No Spring Boot. Modules: Visitor, Applicant, Student, Advisor, Admission Staff, Faculty Committee.

## Tech Stack
- Java 17+
- Maven (build/deps)
- MySQL (storage)
- JDBC (mysql-connector-j)
- Java Swing (GUI)
- VS Code (recommended IDE)
- Apache Tomcat 10 (optional, for future web extension)

## Setup Guide (Windows/macOS/Linux)

1) Install Java 17+
- Download Temurin or Oracle JDK 17.
- Verify: `java -version` prints 17.x.

2) Install Maven
- Install Apache Maven and ensure `mvn -version` works.

3) Install MySQL Server and Workbench
- Create DB and user:
  ```sql
  CREATE DATABASE IF NOT EXISTS university_admissions;
  CREATE USER 'admissions_user'@'localhost' IDENTIFIED BY 'change_me';
  GRANT ALL PRIVILEGES ON university_admissions.* TO 'admissions_user'@'localhost';
  FLUSH PRIVILEGES;
  ```
- Load schema and seed data:
  ```bash
  mysql -u root -p < src/main/resources/schema.sql
  ```

4) Configure DB credentials
- Edit `src/main/resources/config.properties` to match your MySQL settings.

5) VS Code
- Install "Extension Pack for Java".
- Open this folder. VS Code detects `pom.xml` and configures the project.
- Launch config is provided under `.vscode/launch.json`.

6) Build and Run
- Build: `mvn -q -DskipTests package`
- Run (fat JAR):
  ```bash
  java -jar target/university-admission-management-system-0.1.0-SNAPSHOT-jar-with-dependencies.jar
  ```

## Example JDBC connectivity (snippet)
```java
import com.university.admissions.db.DB;
import java.sql.*;

try (Connection conn = DB.getConnection();
     PreparedStatement ps = conn.prepareStatement("SELECT 1")) {
    try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) System.out.println("JDBC OK");
    }
}
```

## Notes on Tomcat 10
This project uses Swing (desktop). If you later add a web module (WAR) for Tomcat 10, consider a separate Maven module with Servlet 6 APIs and a shared library for JDBC code.

## Non-Functional Considerations
- Usability: clear navigation via dashboard.
- Performance: prepared statements, minimal UI blocking (future: background workers).
- Security: move to hashed passwords (e.g., BCrypt), least-privilege DB user.
- Scalability/Reliability: factor JDBC code into services/DAOs; connection pooling can be added.
- Maintainability: modular packages, Maven managed dependencies.
