package repository;

import model.Member;

import java.util.HashMap;
import java.util.Map;

public class Database {
    private Map<String, Member> memberMap=new HashMap<>();

    public void save(String email,Member member){
        memberMap.put(email,member);
    }

    
}
