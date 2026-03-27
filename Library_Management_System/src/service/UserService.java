package service;

import model.Member;
import repository.Database;

public class UserService {

    Database db=new Database();

    public void addMember(String name,String phone,String mail){
         Member member=new Member(name,mail,phone);
         db.save(mail, member);
    }



}
