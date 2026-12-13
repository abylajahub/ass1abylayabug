# Student and Course Management

## A. Project Overview
This is a Java project with three classes: `Student`, `Course` and `Main`.
The goal is to practice in Java: storing student data , insert a group of students inside a course using array and testing everything in `Main`.

In this project, I used:
Encapsulation (`private` fields, getters, setters, and checks in constructors or methods)

Composition (`Course` contains an array of `Student` objects)

Arrays, loops and index boundary checks to avoid crashes

## B. Class Descriptions

### Student
**Fields:** private fields for student info (ID, name, GPA and credits).

**Constructor:** sets values and checks that input values are valid.

**Methods:** getters and setters, method to update GPA, method to check honors status (`isHonors`) and `toString()` to print student info.

### Course
**Composition:** stores `courseName`, `instructor` and a `Student[]` array. A course holds and manages `Student` objects.

**Methods:**
`addStudent(Student s, int index)` — adds a student at `index` if the index is valid and `s` is not `null`.

`courseAverageGPA()` — calculates average GPA across not null students.

`highestCreditStudent()` — finds and returns the student with the most credits.

`toString()` — returns a summary of the course.

## C. Instructions to Compile and Run
Open a terminal in the folder with your `.java` files (`src`) and run:


javac *.java

java Main

## D. Screenshots

![Program output](docs/screenshots/output.png)
## E. Reflections

**What I learned:** Designing `Student` and `Course` with private fields, getters/setters and `toString()` helped show data  operations in `Main`.

**Challenges:** Working with constructors and understanding whole logic of system by dividing them to three parts. Also static methods were a little bit hard to understand at the beginning.

**Benefits:** Organizing `.java` sources, `.gitignore`, `docs/screenshots/output.png` and `README.md`, then committing and tagging release. Overall how to work with IDEA and GitHUb.