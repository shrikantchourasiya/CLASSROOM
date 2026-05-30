import java.util.Scanner;
public class index45 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter Salary : ");
          double S =  sc.nextDouble();
           System.out.println("Enter year of service : ");
          int ex =  sc.nextInt();
         double bonus = 0 ;
          
  if  ( ex > 5){
    bonus = S * 0.05; // 5% bonus
  }

     System.out.println("Net Bonus amount = " +bonus);       
        
         


           sc.close();
  
         
      

    }
}
