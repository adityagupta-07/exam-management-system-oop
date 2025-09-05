package models;

public class Grades extends Student{

    String grades;
    int studentID;
    String subject;

    public Grades(String grades, int studentID, String subject,String studentname,int rollno,int classID) {
        super(studentID, studentname,  rollno, classID);
        this.grades = grades;
        this.studentID = studentID;
        this.subject = subject;
    }

    public String getGrades() {
        return grades;
    }

    public void setGrades(String grades) {
        this.grades = grades;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
