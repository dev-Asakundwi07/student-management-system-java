import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem{

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // Method to add a student
    public void addStudent(){

        System.out.println("===== ADD STUDENT =====");

        System.out.print("Enter student number: ");
        String studentNumber = scanner.nextLine();

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student surname: ");
        String surname = scanner.nextLine();

        System.out.print("Enter student course: ");
        String course = scanner.nextLine();

        System.out.print("Enter year of study: ");
        int yearOfStudy = scanner.nextInt();
        scanner.nextLine();

        Student student = new Student(studentNumber, name, surname, course, yearOfStudy);

        students.add(student);

        System.out.println("Student added successfully!");
        System.out.println("Total students: " + students.size());
    }

    // Method to display all students
    public void displayStudents(){

        if (students.isEmpty()){
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n===== LIST OF STUDENTS =====");

        for (Student student : students) {
            student.displayStudentDetails();
        }

        System.out.println("Total students: " + students.size());
    }

    // Method to search for a student
    public void searchStudent() {

        System.out.print("\nEnter student number to search: ");
        String studentNumber = scanner.nextLine();

        for (Student student : students) {

            if (student.getStudentNumber().equals(studentNumber)) {
                System.out.println("\nStudent found!");
                student.displayStudentDetails();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Method to delete a student
    public void deleteStudent() {

        System.out.print("\nEnter student number to delete: ");
        String studentNumber = scanner.nextLine();

        for (Student student : students) {

            if (student.getStudentNumber().equals(studentNumber)) {
                students.remove(student);
                System.out.println("Student deleted successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Method to display the menu
    public void displayMenu() {

        System.out.println("\n================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.println("================================");
        System.out.print("Choose an option: ");
    }

    // Method to run the application
    public void run() {

        while (true) {

            displayMenu();

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    System.out.println("\nThank you for using the Student Management System!");
                    scanner.close();
                    return;

                default:
                    System.out.println("\nInvalid option. Please try again.");
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        StudentManagementSystem sms = new StudentManagementSystem();

        sms.run();
    }
}