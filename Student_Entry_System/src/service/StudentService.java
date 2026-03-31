package service;

import model.Person;
import model.Student;
import model.Teacher;
import repository.StudentRepository;

import java.util.Map;

public class StudentService {
    StudentRepository studentRepository=new StudentRepository();
   public void addStudent(String name,int roll_no){
       if(studentRepository.viewStuentds().containsKey(roll_no))
       {
           System.out.println("Student present in that roll_no");
       }
       else
       {
          Student std=new Student(name,roll_no);
          studentRepository.save(std);
          System.out.println("Student added successfully");
       }
   }

   public void displayStudents(){
       if(studentRepository.viewStuentds().isEmpty()){
           System.out.println("No Students were added");
       }
       else {
           for (Map.Entry<Integer, Person> e : studentRepository.viewStuentds().entrySet()) {
               System.out.println(e.getValue().getName());
           }
       }
   }

       public void findByRollno(int rollno){
          if(!studentRepository.viewStuentds().containsKey(rollno)){
              System.out.println("No Student is present in the roll no of"+rollno);
          }
          else{
              System.out.println(studentRepository.viewStuentds().get(rollno).getName());
          }
       }

       public void addTeacher(String name,String subject,int id){
           Teacher teacher=new Teacher(name,subject,id);
           studentRepository.save(teacher);
       }


}
