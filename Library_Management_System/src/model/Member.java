package model;

public class Member extends User{
    private String phone;

    public Member(String name,String mail,String phone){
        super(name,mail);
        this.phone=phone;
    }



    @Override
    public void viewProfile() {
       System.out.println("Member"+getName()+" "+getMail());
    }
}
