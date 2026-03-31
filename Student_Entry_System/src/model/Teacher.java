package model;

public class Teacher extends Person{
    private int id;
    private String subject;
    public Teacher(String name,String subject,int id)
    {
       super(name);
       this.subject=subject;
       this.id=id;
    }

    public int getId(){return id;}
    public String getSubject(){
        return subject;
    }

}
