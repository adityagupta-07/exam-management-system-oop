package models;

public class Exam {

    int examID;
    String date;
    int RoomNo;
    boolean isPass;

    public Exam(int examID, String date, int roomNo, boolean isPass) {
        this.examID = examID;
        this.date = date;
        RoomNo = roomNo;
        this.isPass = isPass;
    }

    public int getExamID() {
        return examID;
    }

    public void setExamID(int examID) {
        this.examID = examID;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getRoomNo() {
        return RoomNo;
    }

    public void setRoomNo(int roomNo) {
        RoomNo = roomNo;
    }

    public boolean isPass() {
        return isPass;
    }

    public void setPass(boolean pass) {
        isPass = pass;
    }
}
