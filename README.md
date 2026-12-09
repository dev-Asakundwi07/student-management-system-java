# Student Management System (Java)

A simple, menu-driven console application built in Java for managing student records. This project demonstrates core Object-Oriented Programming (OOP) principles—such as encapsulation, classes, and objects—alongside dynamic data handling using `ArrayList` and `Scanner`.

## Features

* **Add Student:** Register a new student with their student number, first name, surname, course, and year of study.
* **Display All Students:** View a formatted list of all registered students along with the total student count.
* **Search Student:** Quickly look up a specific student's details using their unique student number.
* **Delete Student:** Remove a student record from the system by their student number.
* **Input Validation (Model Level):** Built-in validation rules within the `Student` class setters (e.g., 9-character student number check, no numeric digits in names/surnames, and year of study bounds between 1 and 5).

## Technologies Used

* **Language:** Java (JDK 8 or higher)
* **Core Libraries:** `java.util.ArrayList`, `java.util.Scanner`

## Project Structure

```text
student-management-system-java/
│
├── Student.java                  # Model class representing a Student and their attributes/validation
├── StudentManagementSystem.java  # Main application class handling CLI menu and CRUD operations
└── README.md                     # Project documentation
```

## Getting Started

### Prerequisites

Ensure you have the **Java Development Kit (JDK)** installed on your machine. You can verify this by running:
```bash
java -version
javac -version
```

### Installation & Running the Application

1. *Clone the repository:**
   ```bash
   git clone https://github.com/your-username/student-management-system-java.git
   ```

2. **Navigate to the project directory:**
   ```bash
   cd student-management-system-java
   ```

3. **Compile the Java files:**
   ```bash
   javac Student.java StudentManagementSystem.java
   ```

4. **Run the application:**
   ```bash
   java StudentManagementSystem
   ```

## Usage Example

Once you run the program, you will be greeted with an interactive console menu:

```text
================================
     STUDENT MANAGEMENT SYSTEM
================================
1. Add Student
2. Display All Students
3. Search Student
4. Delete Student
5. Exit
================================
Choose an option: 
```

Simply enter a number from `1` to `5` and follow the on-screen prompts.

## Future Improvements

* Enforce setter validations directly inside the `Student` constructor and during console input.
* Add an **Update Student** feature to edit existing records.
* Implement file persistence (CSV/JSON) or database integration so student data is saved between sessions.
* Add exception handling (`try-catch`) for non-integer menu inputs (`InputMismatchException`).

##  License

This project is open-source and available for educational and personal use.

## AUTHOR
Mpete Asakundwwi. Computer Science student at TUT
