package models;

public class Student {

    int studentID;
    String studentName;
    int Rollno;
    int classID;

//    WAP TO FIND IF THE USER IS ALLOWED TO VOTE?
//    WAP TO CREATE A LOGIN SYSTEM GIVING USER 5 TRIES
//    WAP TO FIND THE SUM OF EVEN AND ODD NUMBERS SEPARATELY USING LOOP
//    WAP THAT TAKES ARRAY LIST OF MARKS AS INPUT AND FINDS GRADE AND PERCENTAGE AND ASSUME EACH SUBJECT IS OF 100 MARKS
    public Student(int studentID, String studentName, int rollno, int classID) {
        this.studentID = studentID;
        this.studentName = studentName;
        Rollno = rollno;
        this.classID = classID;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getRollno() {
        return Rollno;
    }

    public void setRollno(int rollno) {
        Rollno = rollno;
    }

    public int getClassID() {
        return classID;
    }

    public void setClassID(int classID) {
        this.classID = classID;
    }
}
