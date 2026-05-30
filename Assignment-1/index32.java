import java.util.Scanner;
public class index32 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter Number 1 = ");
          int num1 = sc.nextInt();
          System.out.println("Enter Number 2= ");
          int num2 = sc.nextInt();
          
          if(num1 > num2){
            System.out.println("number 1 is greatest " + num1);
          } else 
            System.out.println("number 2 is greatest " +num2);
          
          

           sc.close();
  
         
      

    }
}
