import service.UserService;

import java.util.*;
public class Main {
    public static void main(String[] args) {
        UserService userService=new UserService();
        Scanner in=new Scanner(System.in);
        boolean running=true;
        while(running){
            System.out.println("1.Member");
            System.out.println("2.Librarians");
            System.out.println("3.exit");
            int n=in.nextInt();
            in.nextLine();
            switch (n)
            {
                case 1:
                {
                    System.out.println("Enter your name");
                    String name = in.nextLine();
                    System.out.println("Enter mail id");
                    String mail = in.nextLine();
                    System.out.println("Enter phone no");
                    String phone=in.nextLine();
                    userService.addMember(name,mail,phone);
                    boolean run = true;
                    while (run)
                    {
                        System.out.println("1.to Borrow Book");
                        System.out.println("2.to Return Book");
                        System.out.println("3.to exit");
                        int choose = in.nextInt();
                        in.nextLine();
                        switch (choose)
                        {
                            case 1:
                            {
                                System.out.println("1.enter book name");
                                String b_name = in.nextLine();
                                break;
                            }

                            case 2:
                            {
                                System.out.println("2.enter book name");
                                String b_name = in.nextLine();
                                break;
                            }

                            case 3:
                            {
                                run = false;
                            }

                            default:
                            {
                                System.out.println("Invalid input");
                            }

                        }
                    }
                }
                    case 2:
                    {
                        boolean run=true;
                        while(run) {
                            System.out.println("1.check book is available");
                            System.out.println("2.mark book is borrowed");
                            System.out.println("3.mark book is returned");
                            System.out.println("4.to exit");
                            int choose = in.nextInt();
                            in.nextLine();
                            switch (choose) {
                                case 1: {
                                    System.out.println("1.enter book name");
                                    String b_name = in.nextLine();
                                    break;
                                }

                                case 2: {
                                    System.out.println("2.enter book name");
                                    String b_name = in.nextLine();
                                    break;
                                }

                                case 3: {
                                    System.out.println("3.enter book name");
                                    String b_name = in.nextLine();
                                    break;
                                }

                                case 4: {
                                    run = false;
                                }

                                default: {
                                    System.out.println("Invalid input");
                                }
                            }
                        }
                    }

            }
        }
    }
}