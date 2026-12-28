# Architecture and programming concepts

## Where to look in the code

| Location | Responsibility |
| --- | --- |
| `src/main/java/studentmanagement/Main.java` | Checks the connection, constructs the dependencies, and starts the console. |
| `model/` | Defines the data carried between layers. |
| `dao/` | Runs SQL with JDBC and converts result rows into Java objects. |
| `service/` | Validates inputs and applies rules such as the GPA formula. |
| `util/Database.java` | Reads connection settings and opens a JDBC connection. |
| `ui/ConsoleMenu.java` | Reads input, calls services, and displays results and errors. |
| `database/init.sql` | Creates the tables and inserts sample records. |
| `src/test/java/` | Exercises validation, grade parsing, and GPA arithmetic with JUnit. |

The package paths in the table are relative to `src/main/java/studentmanagement/`.

## Trace one operation

1. For **Add student**, `ConsoleMenu` reads a full line for each field and calls `StudentService.add`.
2. The service trims and validates the name and email before it calls `StudentDao.add`.
3. The DAO prepares an `INSERT` with two `?` placeholders. JDBC binds the name and email as values, including punctuation such as apostrophes.
4. MySQL assigns the ID and enforces email uniqueness. The console reports the result and returns to the menu.

Keeping these responsibilities in separate classes makes it possible to change the console prompts without rewriting SQL and to test business rules without running MySQL. Constructors receive their dependencies directly so you can trace the objects from `Main`.

## Java and JDBC concepts

- **Encapsulation.** DAOs, services, and the database utility keep their collaborators or settings in private fields. Public methods expose the operations the other layers need. The model records have private, final fields and compiler-generated accessors such as `student.name()`.
- **Collections and optional values.** Queries that can return many students use `List<Student>`. A lookup by ID uses `Optional<Student>` because the row may be missing. An `OptionalDouble` distinguishes a missing GPA from a real GPA of zero.
- **Resource management.** Each DAO operation opens a connection and closes it with try-with-resources. The same pattern closes statements and result sets even when a query throws an exception. The console owns a scanner for the session and handles end-of-input.
- **Validation and exceptions.** The console parses whole numbers. The service validates business inputs such as positive IDs, email format, and course credits. MySQL enforces constraints even if two sessions try the same operation. SQL errors reach the console, which gives a readable message without printing credentials.
- **Build and version control.** Maven resolves dependencies and compiles the code for Java 21. JUnit runs during `mvn test` or `mvn package`. Use `git log --oneline --reverse` to see how the project grew from student CRUD.

## Data rules

- Students have a generated numeric ID, a name, and a unique email. Name search uses a case-insensitive substring match under the database's collation.
- Courses have a generated numeric ID, a unique code, a title, and 1 to 6 credits. Use the numeric ID when enrolling or grading.
- Enrollments connect students and courses. The pair of IDs forms the primary key, so each student can enroll in a given course once. Foreign keys require both records to exist. Grade is optional until recorded.
- Student deletion removes that student's enrollments and grades through a foreign-key cascade. MySQL blocks deletion of a course while it has enrollments.
- Saving a grade assigns or replaces the value on an existing enrollment. A, B, C, D, and F carry 4, 3, 2, 1, and 0 points respectively.
- GPA is weighted by course credits. Multiply each recorded grade's points by the course credits, sum those products, then divide by the sum of graded credits. F contributes credits and zero points. Ungraded courses contribute neither. The console rounds to two decimal places for display. GPA uses current course credits, so editing a course's credits can change GPAs.
