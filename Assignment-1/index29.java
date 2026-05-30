import java.util.Scanner;
public class index29 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter the Number 1 = ");
          int num1 = sc.nextInt();
          System.out.println("Enter the Number 2 = ");
          int num2 = sc.nextInt();
          System.out.println("Enter  operator (+,-,*,/)");
          char op = sc.next().charAt(0);
      
      switch (op) {
        case '+' :
          System.out.println("Result = "+ (num1 + num2));
          break;
         case '-' :
          System.out.println("Result = "+ (num1 - num2));
          break;
           case '*' :
          System.out.println("Result = "+ (num1*num2));
          break;
          case '/' :
            if(num2 != 0)
          System.out.println("Result = "+ (num1/num2));
           else 
            System.out.println("Division by zero is not possible.");
          break;
           
           default :
          System.out.println("Invalid Operator");
          break;

      }
                   sc.close();
  
         
      

    }
}
