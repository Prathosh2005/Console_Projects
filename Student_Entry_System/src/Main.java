import service.StudentService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       boolean run=true;
       Scanner in=new Scanner(System.in);
        StudentService studentService=new StudentService();
       while(run){
           System.out.println("\n1.Add Student");
           System.out.println("2.View all Stuendents");
           System.out.println("3.Search by roll no");
           System.out.println("4.Add Teacher");
           System.out.println("5.exit\n");
           int n=in.nextInt();
           in.nextLine();
           switch (n){
               case 1:{
                   System.out.println("enter student name:");
                   String name=in.nextLine();
                   System.out.println("enter student roll no:");
                   int roll_no=in.nextInt();
                   in.nextLine();
                   studentService.addStudent(name,roll_no);
                   break;
               }
               case 2:{
                 studentService.displayStudents();
                 break;
               }
               case 3:{
                   System.out.println("enter the roll no");
                   int num=in.nextInt();
                   in.nextLine();
                   studentService.findByRollno(num);
                   break;
               }
               case 4:{
                   System.out.println("Enter Teacher id:");
                   int id=in.nextInt();
                   in.nextLine();
                   System.out.println("Enter Teacher Name:");
                   String t_name=in.nextLine();
                   System.out.println("Enter the Subject:");
                   String subject=in.nextLine();
                   studentService.addTeacher(t_name,subject,id);
                   break;
               }
               case 5: {
                   run = false;
                   break;
               }


               default:
                   System.out.println("Enter a valid number");

           }
       }
    }
}