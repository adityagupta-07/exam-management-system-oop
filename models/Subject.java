package models;

public class Subject {

    String name;
    int subjcetID;
    int fullmarks;
    int passmarks;

    public Subject(String name, int subjcetID, int fullmarks, int passmarks) {
        this.name = name;
        this.subjcetID = subjcetID;
        this.fullmarks = fullmarks;
        this.passmarks = passmarks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSubjcetID() {
        return subjcetID;
    }

    public void setSubjcetID(int subjcetID) {
        this.subjcetID = subjcetID;
    }

    public int getFullmarks() {
        return fullmarks;
    }

    public void setFullmarks(int fullmarks) {
        this.fullmarks = fullmarks;
    }

    public int getPassmarks() {
        return passmarks;
    }

    public void setPassmarks(int passmarks) {
        this.passmarks = passmarks;
    }
}
