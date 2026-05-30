import java.util.Scanner;
public class index30 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter number 1");
          int num1 = sc.nextInt();
          System.out.println("Enter Number 2");
          int num2 = sc.nextInt();;
          System.out.println("Enter Number 3");
          int num3 = sc.nextInt();;
          System.out.println("Enter Number 4");
          int num4 = sc.nextInt();
          
          if(num1 < num2 && num1 < num3 && num1 <num4){
            System.out.println("number 1 is lowest number "+ num1);
          }else if(num2 < num1 && num2 < num3 && num2<num4){
            System.out.println("number 2 is lowest number "+ num2);
          }else if(num3< num2 && num3< num1 && num3 <num4){
            System.out.println("number 3 is lowest number "+ num3);
          } else {
            System.out.println("number 4 is lowest " +num4);
          }

           sc.close();
  
         
      

    }
}
