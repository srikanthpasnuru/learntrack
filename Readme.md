LearnTrack

This is a simple Java console application to manage students, courses, and enrollments.
I built this project to practice core Java concepts like OOP, packages, and basic exception handling.

---

Features

* Add and view students
* Add and view courses
* Enroll a student into a course
* View all enrollments

---
 Project Structure

```
src/com/airtribe/learntrack/
  entity      -> Classes like Student, Course, Enrollment
  service     -> Logic for managing data
  ui          -> Main class (console menu)
  exception   -> Custom exception classes
  util        -> Helper classes like IdGenerator

docs/
  Setup_Instructions.md
  JVM_Basics.md
  Design_Notes.md
```

---

OOP Concepts Used

* Encapsulation (using private variables and getters/setters)
* Inheritance (Person → Student)
* Polymorphism (method overriding)

---

 How to Run

Compile:

```
javac com/airtribe/learntrack/ui/Main.java
```

Run:

```
java com.airtribe.learntrack.ui.Main
```

---

 Sample Menu

```
1. Add Student
2. View Students
3. Add Course
4. View Courses
5. Enroll Student
6. View Enrollments
7. Exit
```

---

Notes

* Data is stored in memory using ArrayList (no database used)
* IDs are generated using a simple static counter
* This is a basic version and can be extended further

--- Author

Srikanth Pasnuru
Srikanth pasnuru
