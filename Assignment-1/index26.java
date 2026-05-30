import java.util.Scanner;
public class index26 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter the cost of bike");
          double p= sc.nextDouble();
          double tax;

          if(p > 100000){
            tax = p*0.15;   // 15/100 = .15
            System.out.println(tax);
            }  else if ( p > 50000 && p<=100000) {
             tax = p*.10;   // 10/100 = .10
              System.out.println(tax);
          } else  {
            tax = p * .05;  // 5/100 = 0.05
             System.out.println(tax);
          }
                   sc.close();
  
         
      

    }
}
