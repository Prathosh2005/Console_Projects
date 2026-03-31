package repository;

import model.Person;
import model.Student;
import model.Teacher;

import java.util.HashMap;
import java.util.Map;

public class StudentRepository {
    private Map<Integer, Person> studentMap=new HashMap<>();

    public void save(Student std){
        studentMap.put(std.getRoll_no(), std);
    }
    public void save(Teacher teacher){studentMap.put(teacher.getId(),teacher);}

    public Map<Integer,Person> viewStuentds(){
        return studentMap;
    }




}
