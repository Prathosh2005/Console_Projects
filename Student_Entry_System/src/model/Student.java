package model;

public class Student extends Person{
    private int roll_no;
    public Student(String name,int roll_no){
        super(name);
        this.roll_no=roll_no;
    }


    public int getRoll_no(){
        return roll_no;
    }
}
