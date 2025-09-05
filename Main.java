import models.Student;
import models.Grades;
import models.Subject;
import models.Exam;
import models.Result;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(1, "Aditya", 12, 25);
        Student s2 = new Student(2, "adi", 27, 261);

        Grades g1 = new Grades("A", 1, "Mathematics");
        Subject subject1 = new Subject("Mathematics", 101, 100, 40);
        Exam exam1 = new Exam(1, "2024-11-10", 201, true);
        Result result1 = new Result("A", 85.5f, "Excellent");

        System.out.println("Student 1: " + s1.getStudentName());
Name	Last commit message	Last commit date
parent directory
..
Area_of_circle.java
Initial commit
4 months ago
Even_or_odd.java
Initial commit
4 months ago
Simple_interest.java
Initial commit
4 months ago
Sum_of_2_numbers.java
Initial commit
4 months ago

        System.out.println("Student 1 Grade in " + g1.getSubject() + ": " + g1.getGrades());
        System.out.println("Subject full marks: " + subject1.getFullmarks());
        System.out.println("Exam Date: " + exam1.getDate());
        System.out.println("Result Remarks: " + result1.getRemarks());
    }
}



//  - **JDBC (Java Database Connector)**
//  - **SQLite**
//  - **Differences Between SQLite and SQL**
//  - **DB Browser**
//  - **Maven**