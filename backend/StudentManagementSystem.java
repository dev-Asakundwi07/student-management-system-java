import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // Method to add a student
    public void addStudent() {

        System.out.println("===== ADD STUDENT =====");

        String studentNumber;

        while (true) {
            System.out.print("Enter student number: ");
            studentNumber = scanner.nextLine().trim();

            // Check for empty student number
            if (studentNumber.isEmpty()) {
                System.out.println("Student number cannot be empty! Please try again.");
                continue;
            }

            // Check whether student number contains exactly 9 digits
            if (!studentNumber.matches("\\d{9}")) {
                System.out.println("Invalid student number! It must contain exactly 9 digits.");
                continue;
            }

            // Check for duplicate student numbers
            boolean isDuplicate = false;

            for (Student student : students) {
                if (student.getStudentNumber().equals(studentNumber)) {
                    isDuplicate = true;
                    break;
                }
            }

            if (isDuplicate) {
                System.out.println("This student number already exists! Please enter another one.");
                continue;
            }

            // Student number is valid and unique, break the loop
            break;

        }

        String name;

        while (true) {

            System.out.print("Enter student name: ");
            name = scanner.nextLine().trim();

            // Check for empty name
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty! Please try again.");
                continue;
            }

            // Check whether the name contains only letters and spaces
            if (name.matches("\\p{L}+(?:['-]\\p{L}+)*(?: \\p{L}+(?:['-]\\p{L}+)*)*")) {
                break;
            } else {
                System.out.println("Invalid name! Please try again.");
            }
        }

        String surname;

        while (true) {
            System.out.print("Enter student surname: ");
            surname = scanner.nextLine().trim();

            // Check for empty surname
            if (surname.isEmpty()) {
                System.out.println("Surname cannot be empty! Please try again.");
                continue;
            }

            // Check whether the surname contains only letters, spaces, apostrophes, and
            // hyphens
            // Letters, with single hyphens/apostrophes between letters, and single spaces
            // between words.
            if (surname.matches("\\p{L}+(?:['-]\\p{L}+)*(?: \\p{L}+(?:['-]\\p{L}+)*)*")) {
                break;
            } else {
                System.out.println("Invalid surname! Please enter a valid surname.");
            }
        }

        String course;

        while (true) {
            System.out.print("Enter student course: ");
            course = scanner.nextLine().trim();

            // Check for empty course
            if (course.isEmpty()) {
                System.out.println("Course cannot be empty! Please try again.");
                continue;
            }

            // course is valid, break the loop
            break;
        }

        int yearOfStudy;

        while (true) {
            System.out.print("Enter year of study: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Year cannot be empty! Try again.");
                continue;
            }

            try {
                yearOfStudy = Integer.parseInt(input);

                if (yearOfStudy >= 1 && yearOfStudy <= 5) {
                    break;
                } else {
                    System.out.println("Year must be between 1 and 5. Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }

        Student student = new Student(studentNumber, name, surname, course, yearOfStudy);

        students.add(student);

        System.out.println("Student added successfully!");
        System.out.println("Total students: " + students.size());
    }

    // Method to display all students
    public void displayStudents() {

        if (students.isEmpty()) {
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

        System.out.print("Enter student number to search: ");
        String studentNumber = scanner.nextLine().trim();

        Student student = findStudent(studentNumber);

        if(student != null){
            System.out.println("Student Found!");
            student.displayStudentDetails();
        }else{
            System.out.println("Student not found.");
        }
    }

    //Find Student (New Method)
    private Student findStudent(String studentNumber){
        for(Student student : students){
            if(student.getStudentNumber().equals(studentNumber)){
                return student;
            }
        }

        return null;
    }

    // Method to delete a student
    public void deleteStudent() {

        System.out.print("\nEnter student number to delete: ");
        String studentNumber = scanner.nextLine().trim();

        for (Student student : students) {

            if (student.getStudentNumber().equals(studentNumber)) {
                students.remove(student);
                System.out.println("Student deleted successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Method to update a student   
    public void updateStudent(){
           System.out.println("===== UPDATE STUDENT =====");

           System.out.print("Enter student number: ");
           String studentNumber = scanner.nextLine().trim();
           
           Student student = findStudent(studentNumber);

            if(student != null){
                System.out.println("Student Found!");
                student.displayStudentDetails();
   
                String choice = "";

                while(!choice.equals("5")){

                    //Update sub-menu
                    System.out.println("===== UPDATE STUDENT DETAILS =====");
                    System.out.println("1. Update Name");
                    System.out.println("2. Update Surname");
                    System.out.println("3. Update Course");
                    System.out.println("4. Update Year of Study");
                    System.out.println("5. Cancel");

                    System.out.print("Choose an option: ");
                    choice = scanner.nextLine().trim();

                    //System.out.println("You selected: " + choice);

                    switch(choice){
                        case "1":
                            System.out.print("Enter new name: ");
                            String newName = scanner.nextLine().trim();
                            
                            if(student.setName(newName)){
                                    System.out.println("Name updated successfully!");
                                    student.displayStudentDetails();
                            }
                        break;

                        case "2":
                            System.out.print("Enter new surname: ");
                            String newSurname = scanner.nextLine().trim();

                            if(student.setSurname(newSurname)){
                                System.out.println("Surname updated successfully!");
                                student.displayStudentDetails();
                            }
                        break;
                        
                        case "3":
                            System.out.print("Enter new course: ");
                            String newCourse = scanner.nextLine().trim();

                            if(student.setCourse(newCourse)){
                                System.out.println("Course updated successfully!");
                                student.displayStudentDetails();
                            }
                        break;
                        
                        case "4":
                            System.out.print("Enter new year of study: ");
                            String yearInput = scanner.nextLine().trim();

                            try{
                                int newYear = Integer.parseInt(yearInput);
                                if(student.setYearOfStudy(newYear)){
                                    System.out.println("Year of study updated successfully!");
                                    student.displayStudentDetails();
                                }    
                            } catch(NumberFormatException e){
                                System.out.println("Invalid input! Please enter a number.");
                            }
                        break;    

                        case "5":
                            System.out.println("Update cancelled.");
                        break;
                        
                        default:
                            System.out.println("Invalid option! Please choose between 1 and 5.");
                    }
                }                       
            }else{
                System.out.println("Student not found.");
            }
    }

    // Method to display the menu
    public void displayMenu() {

        System.out.println("================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Update Student");
        System.out.println("6. Exit");
        System.out.println("================================");
        System.out.print("Choose an option: ");
    }

    // Method to run the application
    public void run() {

        while (true) {

            displayMenu();

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty! Please enter a number.");
                continue; // Return to the beginning of the loop
            }

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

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
                    updateStudent();
                    break;

                case 6:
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
