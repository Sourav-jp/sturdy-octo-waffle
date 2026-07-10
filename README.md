# 🎓 Student Management System (SMS)

A terminal-based **Student Management System** developed in Java. The project acts as a learning platform for key Object-Oriented Programming (OOP) paradigms by managing student registries, compiling subject grades, tracking performance metrics, and generating analytical department-level statistics.

---

## 🛠️ Features

- **Registry Management**: Add new students with age, email, and department details.
- **Grades & Marks Tracker**: Input marks for an arbitrary number of subjects (grades automatically mapped to S/A/B/C/D/F scales).
- **Tabular Registry Overview**: Display all students in a neatly formatted command-line table (showing ID, Name, Age, Department, GPA Average, and Letter Grade).
- **Dynamic Student Ranking**: Sort and display student ranks in descending order based on their overall averages.
- **Department Statistics**:
  - Filter students by department (e.g., MCA, MBA).
  - Compute department-level averages, highest/lowest GPA scores, and overall pass rates (minimum passing average is 50%).
- **Interactive Search**: Search students dynamically by name (partial lookup) or view a comprehensive report card via Student ID.
- **Sample Data Pre-loaded**: Startup initializes the database with 6 mock student records and marks to demo ranking and stats immediately.

---

## 🧱 Object-Oriented Programming (OOP) Design

This project demonstrates clean structural separation via OOP principles:

1. **Abstraction**:
   - `Person` is an `abstract` base class that outlines the foundational contract of any individual.
   - It declares the abstract method `public abstract void display();`, ensuring any derived class implements its own presentation layer.
2. **Inheritance**:
   - `Student` extends `Person` (`class Student extends Person`).
   - It inherits base parameters (`name`, `age`, `email`) while adding academic properties (`studentId`, `department`, `marksList`).
3. **Polymorphism**:
   - **Method Overriding**: The `Student` class overrides `Person`'s abstract `display()` method to render a visual console report card displaying courses, averages, and pass/fail status.
4. **Encapsulation with Data Validation**:
   - Class variables are strictly `private`.
   - Setters enforce strict input filters:
     - `setAge()` ensures age lies between 1 and 119.
     - `setEmail()` rejects addresses missing the `@` symbol.
     - `setName()` prevents null or empty names.
     - `addMark()` restricts subject scores between 0 and 100.

---

## 📁 Project Structure

All source files are located in the `SMS/` directory:

```text
SMS/
├── SMSMain.java        # Main class; renders the console menu loops
├── StudentManager.java # Controller class handling lists, search queries, rankings, and department stats
├── Student.java        # Subclass representing a student; computes grades, averages, and card displays
└── Person.java         # Abstract base class defining common personal attributes and input validation
```

---

## 🚀 How to Build and Run

To compile and execute the application locally:

1. Open your terminal/command prompt.
2. Navigate to the `SMS` directory:
   ```bash
   cd SMS
   ```
3. Compile all Java source files:
   ```bash
   javac *.java
   ```
4. Run the main application:
   ```bash
   java SMSMain
   ```

---

## 💻 Sample Terminal Interface

```text
✓ Sample data loaded (6 students)

    ╔══════════════════════════════════════════════╗
    ║     STUDENT MANAGEMENT SYSTEM (OOP Demo)     ║
    ║        Syasan's Career Analytics             ║
    ╚══════════════════════════════════════════════╝

    ┌─── MENU ───────────────────────┐
    │  1. Add New Student            │
    │  2. View All Students          │
    │  3. Search Student (by name)   │
    │  4. View Student Detail (by ID)│
    │  5. Student Ranking            │
    │  6. Department Statistics      │
    │  7. Remove Student             │
    │  8. Exit                       │
    └────────────────────────────────┘
    Enter choice: 
```
