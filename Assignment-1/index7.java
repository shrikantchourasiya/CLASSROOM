import java.util.Scanner;
public class index7 {
        public static void main(String args[]){
            Scanner sc = new  Scanner(System.in);
        System.out.println("Enter your Name :");
        String name = sc.next();
        System.out.println("Enter your age :");
        int age = sc.nextInt();
        System.out.println("Enter your Salary :");
        int salary = sc.nextInt();
        System.out.println( name  + "  " +age  + " " +salary);
        sc.close();
    }
}
