# Independent practice

First run the sample workflow in [the README](../README.md). Read `StudentDao.findById` and `EnrollmentService.calculateGpa` from top to bottom. Then create a branch for your exercises.

```sh
git switch -c practice/student-management
```

## 1. Sort the student list by name

Change the list query to sort by name, then by ID. Add two students with the same name and different emails. Verify both appear in ID order and that searching by ID still works.

## 2. Search for courses by code

Add an exact code search from the menu. Reuse the existing code normalization rule and follow the student ID lookup across the DAO, service, and console for a pattern. Check lowercase input and an unknown code.

## 3. Count graded credits

Show how many credits were used to calculate the GPA on option 13. Use enrollments with A, F, and a missing grade to check which courses count. Add a unit test for the calculation before updating the console.

## 4. Drop a course enrollment

Allow the user to remove one enrollment using the student ID and course ID. Show a confirmation because the action removes its recorded grade. Check that the other enrollments remain and that the student's GPA updates.

## 5. Extend the grading scale

Design a scale with plus and minus grades. Update the enum, grade parsing, the SQL column and constraint, the console prompt, and the tests. Think through how to apply the SQL changes to a database that already contains records, then verify an original grade and a plus or minus grade together.

Run `./mvnw test` after each exercise. Write one Git commit per exercise so you can review and explain each change.
