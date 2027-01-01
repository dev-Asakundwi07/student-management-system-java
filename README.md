# Student Management System (Java)

A menu-driven console application built in Java for managing student records. It is a learning and portfolio project that uses classes, objects and encapsulation, stores records in an `ArrayList`, and reads user input with `Scanner`. Every prompt validates its input, so bad data is rejected and the program does not crash.

## 📋 Features

* **Add Student:** Register a student with a student number, name, surname, course and year of study. Each field is validated before the student is saved (see [Validation Rules](#-validation-rules)).
* **Display All Students:** View a formatted list of every registered student and the total count.
* **Search Student:** Look up a student by student number.
* **Update Student:** Find a student by number, then change their name, surname, course or year of study from a sub-menu. The student number cannot be changed.
* **Delete Student:** Remove a student by student number.
* **Safe menu input:** Letters, empty input or spaces at any prompt show a message instead of crashing the program.

## ✅ Validation Rules

| Field | Rule |
|---|---|
| Student number | Exactly 9 digits, and it must not already exist in the system |
| Name and surname | Cannot be empty. Letters only, with single hyphens or apostrophes between letters (for example `Mary-Anne`, `O'Neil`) and single spaces between words |
| Course | Cannot be empty |
| Year of study | A whole number from 1 to 5 |
| Menu choices | Must be a number that matches a menu option |

Input is trimmed before it is checked, so a value of only spaces counts as empty.

## 🛠️ Technologies Used

* **Language:** Java (JDK 8 or higher)
* **Core libraries:** `java.util.ArrayList`, `java.util.Scanner`
* **Techniques:** regular expressions (`String.matches`), `try-catch` exception handling, input-validation loops, helper methods
* **Frontend (in progress):** HTML, CSS and JavaScript
* **Tools:** Git, GitHub, VS Code

## 📂 Project Structure

```text
StudentManagementSystem/
│
├── backend/
│   ├── Student.java                  # Model class: student data, getters, setters and display
│   └── StudentManagementSystem.java  # Main class: menu, input validation and add/display/search/update/delete
├── frontend/
│   ├── index.html                    # Login page
│   ├── css/
│   │   └── login.css                 # Login page styles
│   ├── js/
│   │   ├── login.js                  # Login page logic: validation, email type check and PIN show/hide
│   │   └── theme.js                  # Shared Light/Dark theme toggle (remembers the choice)
│   └── assets/
│       └── tat-logo.jpg              # TAT logo
├── .gitignore                        # Keeps compiled and editor files out of the repository
├── LICENSE                           # MIT license
└── README.md                         # Project documentation
```

## 🚀 Getting Started

### Prerequisites

Install the **Java Development Kit (JDK)** and check it works:

```bash
java -version
javac -version
```

### Installation and Running

1. **Open a terminal in the `backend` folder:**
   ```bash
   cd backend
   ```

2. **Compile:**
   ```bash
   javac Student.java StudentManagementSystem.java
   ```

3. **Run:**
   ```bash
   java StudentManagementSystem
   ```

## 💻 Usage Example

```text
================================
     STUDENT MANAGEMENT SYSTEM
================================
1. Add Student
2. Display All Students
3. Search Student
4. Delete Student
5. Update Student
6. Exit
================================
Choose an option: 1
===== ADD STUDENT =====
Enter student number: 123
Invalid student number! It must contain exactly 9 digits.
Enter student number: 123456789
Enter student name: Thabo
Enter student surname: Mabaso-Dlamini
Enter student course: Diploma in Computer Science
Enter year of study: 1
Student added successfully!
Total students: 1
```

Enter a number from `1` to `6` and follow the prompts. The student number above is made up for the example.

## 🌐 Frontend (in progress)

The `frontend` folder holds a responsive login page built with HTML, CSS and JavaScript. It has the TAT logo, email and PIN fields, a Show PIN button and a Dark Mode button.

**What `login.js` does:**
* Checks that the email and PIN fields are filled in, that the email is valid and that the PIN is exactly 5 digits.
* Tells staff and student email addresses apart.
* Shows or hides the PIN when the button is clicked.

**What `theme.js` does:**
* Switches between Light and Dark themes and remembers the choice in the browser.
* It lives in its own file so that the dashboard pages can reuse it.

**Current status:** the login form is a prototype. It only checks the format of what is typed, and it is not connected to the Java backend or a database, so no real login happens yet.

**To view it:** open `frontend/index.html` in a browser, or right-click it in VS Code and choose **Open with Live Server**.

## ⚠️ Known Limitations

* **Data is not saved.** Students are kept in memory, so they disappear when the program closes.
* **Update uses simpler name rules than Add.** The `Student` setters accept English letters, spaces, hyphens and apostrophes, while Add also accepts accented letters and checks hyphen and apostrophe placement. The plan is to share one rule between them.
* **The constructor does not validate.** Validation currently happens in the input loops in `StudentManagementSystem`, not in the `Student` constructor.

## 🔮 Future Improvements

**Next steps (current console app)**
* Use one shared name and surname rule for Add and Update.
* Reuse the `findStudent` helper in Delete and in the duplicate check.
* Move the repeated input loops into reusable helper methods.
* Enforce validation inside the `Student` class so a `Student` object can never hold invalid data.
* Save and load students from a file (CSV or JSON) so data survives between sessions.

**Next steps (frontend)**
* Build the dashboard pages for each user role.
* Connect the login page to a backend so that real authentication can happen.

**Longer term**
* Move storage to a relational database (MySQL) with a `UNIQUE` constraint on student numbers.
* **Smart student number generation:** let an administrator choose between automatic, custom or manual numbers. Uniqueness will be enforced by the database, and numbering rules will be configurable per institution.
* Build a Spring Boot backend with REST APIs, plus a web interface.
* Add lecturer, module and marks management.
* Add role-based portals for students, lecturers, administrators and super administrators, with account approval for student self-registration.
* Add unit tests and project documentation (requirements, UML and ER diagrams).

## 👤 Author

**Asakundwi Mpete**
Computer Science Student at Tshwane University of Technology (TUT)

## 📄 License

This project is open-source and available for educational and personal use.
