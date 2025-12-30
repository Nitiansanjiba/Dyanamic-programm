package RevisionDP;

public class Deparment {
    private  String  name;
    private int number;
    private  String college;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    
    Deparment(String name,int number,String college){
        this.name=name;
        this.number=number;
        this.college=college;
    }
}
