import java.util.Scanner;
public class index38{
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter Number 1 : ");
          int  a = sc.nextInt();
          System.out.println("Enter number 2 : ");
          int  b  = sc.nextInt();
          System.out.println("Enter Operators + , > , == : ");
          String op  = sc.next();

          switch (op){
            case "+" :
              System.out.println("addition of two Numbers = " + (a + b));
              break;
              case ">" :
                if (a > b){
                  System.out.println("a is greatest " +a);
                } else 
                  System.out.println("b is greatest " + b);
                  break;
                case "==" :
                  if (a ==b){
                    System.out.println("both are equal ");
                  } else 
                    System.out.println("number is not equal");
                    break;
                    default:
                      System.out.println("Invalid Input");

          }
        
            sc.close();
          

    }
}
