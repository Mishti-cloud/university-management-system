# RUN.md

How to run, test, and develop.

Run the application
```bash path=null start=null
# From the project root
mvn -q -DskipTests package
java -jar target/university-admission-management-system-0.1.0-SNAPSHOT-jar-with-dependencies.jar
```

Run with VS Code
- Open the folder, then run the launch config: Run > Run Without Debugging > "Run ApplicationMain".

Database tips
- Ensure src/main/resources/config.properties has valid MySQL credentials and URL.
- Click "Test DB" on the login screen to verify connectivity.

Run tests
```bash path=null start=null
# All tests
mvn -q test

# Single test class
mvn -q -Dtest=SomeTest test

# Single test method
mvn -q -Dtest=SomeTest#someMethod test
```

Common issues
- Access denied: fix db.user/db.password in config.properties and ensure MySQL is running.
- Unknown database: first run will auto-create DB/tables, or run schema.sql manually:
```bash path=null start=null
mysql -u root -p < src/main/resources/schema.sql
```
