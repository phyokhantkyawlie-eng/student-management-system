# Student Management System

A Java 21 console application backed by MySQL. Practice Java classes and records, prepared statements, relational database design, and unit testing in a small Maven project.

The console supports student CRUD and search by ID or partial name, course CRUD, enrollment, recording and updating grades, and displaying a student's courses and GPA.

## 1. Install the tools

Install a Java 21 JDK, MySQL 8.0.16 or later, and Git. The included Maven Wrapper downloads Maven 3.9.11 on first use. Start your local MySQL server. Open a terminal in the project folder and check the tools.

```sh
java --version
./mvnw --version
mysql --version
git --version
```

Check that Maven reports Java 21. If it reports another version, update your terminal's `JAVA_HOME` and `PATH`.

## 2. Initialize MySQL

Run this once against a fresh project database using a MySQL administrator account. Replace `root` with your administrator's username if needed. The script creates the tables and loads fictional sample records.

```sh
mysql -u root -p < database/init.sql
```

Open the MySQL shell with `mysql -u root -p` and create a dedicated local account. Replace the example password with one you choose.

```sql
CREATE USER 'student_app'@'127.0.0.1' IDENTIFIED BY 'replace-with-your-password';
GRANT SELECT, INSERT, UPDATE, DELETE ON student_management.*
    TO 'student_app'@'127.0.0.1';
EXIT;
```

## 3. Build, configure, and run

Build the runnable JAR. Maven runs the unit tests and packages the MySQL driver with the application.

```sh
./mvnw clean package
```

In the same terminal that will run Maven, enter the app user's password at the prompt.

```sh
export DB_USER=student_app
printf 'MySQL application password: '
read -rs DB_PASSWORD
printf '\n'
export DB_PASSWORD
java -jar target/student-management-system-1.0.0.jar
```

The default JDBC URL is `jdbc:mysql://127.0.0.1:3306/student_management`. Set `DB_URL` before launching if you use a different host, port, or schema. The app reads credentials from the environment. Press `0` at the menu to exit. Run `unset DB_PASSWORD` to clear the password variable from your terminal afterward.

If the connection fails, check the MySQL service, the database name, the user's host and grants, and the password. To run the database-free unit tests separately, use `./mvnw test` when you only need the tests. On Windows, use `mvnw.cmd` in place of `./mvnw`.

## 4. Try the sample records

On a fresh database, choose option 2 to list students and option 8 to list courses. Choose option 13 for student 1, Alex Morgan. Alex's 4-credit A and 3-credit B produce a GPA of **3.57**. The ungraded third course appears in the list and is excluded from the calculation.

To try the complete workflow, add a student, find them by name, and note their ID. Update their email, add a course, and use option 8 to find its ID. Enroll the student in that course. Option 13 shows an ungraded enrollment and no GPA. Save a grade with option 12, run it again with a different grade, and verify the GPA reflects the change. Try canceling the student's deletion before confirming it. Confirming removes their enrollments and grades, after which you can delete the course.

## Project documentation

- [Architecture and programming concepts](docs/PROJECT_GUIDE.md)
- [Independent practice exercises](docs/LEARNING_GUIDE.md)
