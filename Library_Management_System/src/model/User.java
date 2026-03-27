package model;

public abstract class User {
    private String name;
    private String mail;

    public User(String name,String mail){

        this.name=name;
        this.mail=mail;
    }

    public String getName(){
        return name;
    }

    public String getMail(){
        return mail;
    }

    public abstract void viewProfile();

}
