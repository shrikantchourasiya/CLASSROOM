import java.util.Scanner;
public class index35 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter Choice (C/F");
          char choice = sc.next().charAt(0);
          switch (choice){
            case 'C' :
            case 'c' :
               System.out.println("Enter Temperature in fahrenheit : ");
          double  f = sc.nextDouble();
          double  c = (f - 32) * 5/9;
          System.out.println(" Temperature in Celsius =  " +c);
          break;
           case 'F' :
            case 'f' :
               System.out.println("Enter Temperature in Celsius : ");
          double  cel= sc.nextDouble();
          double  fah= (cel * 9 / 5) + 32;
          System.out.println(" Temperature in Fahrenheit =  " +fah);
          break;
         default :
         System.out.println("Invalid Choice!");
          }
          
    sc.close();
  
           }
}
