package models;

public class Try extends Try_parent{

    String name;

    public Try(String name, int grade) {
        super(grade);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
