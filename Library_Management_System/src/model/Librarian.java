package model;

public class Librarian extends User{

    public Librarian(String name,String mail) {
        super(name,mail);
    }

    @Override
    public void viewProfile() {
        System.out.println("Librarian:"+getName()+" "+getMail());
    }
}
