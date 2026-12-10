public class Student{
    private String studentNumber;
    private String name;
    private String surname;
    private String course;
    private int yearOfStudy;
     
    public Student(String studentNumber, String name, String surname, String course, int yearOfStudy){
        this.studentNumber = studentNumber;
        this.name = name;
        this.surname = surname;
        this.course = course;
        this.yearOfStudy = yearOfStudy; 
    }

    public String getStudentNumber(){
        return studentNumber;
    }

    public String getName(){
        return name;
    }

    public String getSurname(){
        return surname;
    }

    public String getCourse(){
        return course;
    }

    public int getYearOfStudy(){
        return yearOfStudy;
    }

    public void setStudentNumber(String studentNumber){
        if(studentNumber != null && studentNumber.length() == 9){
            this.studentNumber = studentNumber;
        }else{
            System.out.println("Student number must contain exactly 9 characters.");
        }
    }

    public boolean setName(String name){
        if(name == null || name.trim().isEmpty()){
            System.out.println("Try again! The name cannot be empty");
            return false;
        }else if(!name.matches("[a-zA-Z '-]+")){
            System.out.println("Try again! The name can only contain letters, spaces, and apostrophes");
            return false;
        }else{
            this.name = name;
            return true;
        }
    }

    public boolean setSurname(String surname){
        if(surname == null || surname.trim().isEmpty()){
            System.out.println("Try again! The surname cannot be empty");
            return false;
        }else if(!surname.matches("[a-zA-Z '-]+")){
            System.out.println("Try again! The surname can only contain letters, spaces, and apostrophes");
            return false;
        }else{
            this.surname = surname;
            return true;
        }
    }

    public boolean setCourse(String course){
        if(course == null || course.trim().isEmpty()){
            System.out.println("Try again! The course cannot be empty");
            return false;
        }else{
            this.course = course;
            return true;
        }
    }

    public boolean setYearOfStudy(int yearOfStudy){
        if(yearOfStudy < 1 || yearOfStudy > 5){
            System.out.println("Try again! The year of study must be between 1 and 5");
            return false;
        }else{
            this.yearOfStudy = yearOfStudy;
            return true;
        }
    }

    public void displayStudentDetails(){
        System.out.println("===== STUDENT DETAILS =====");
        System.out.println("Student Number: " + studentNumber);
        System.out.println("Name: " + name);
        System.out.println("Surname: " + surname);
        System.out.println("Course: " + course);
        System.out.println("Year of Study: " + yearOfStudy);
        System.out.println("===========================");
    }
}