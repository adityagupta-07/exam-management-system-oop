package models;

public class Result extends Student{

    String grades;
    float percentage;
    String remarks;

    public Result(String grades, float percentage, String remarks) {
        this.grades = grades;
        this.percentage = percentage;
        this.remarks = remarks;
    }

    public String getGrades() {
        return grades;
    }

    public void setGrades(String grades) {
        this.grades = grades;
    }

    public float getPercentage() {
        return percentage;
    }

    public void setPercentage(float percentage) {
        this.percentage = percentage;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
