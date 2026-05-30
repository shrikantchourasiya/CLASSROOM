import java.util.Scanner;
public class index31 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter Year");
          int year = sc.nextInt();
          if(year % 4 == 0){
            System.out.println("year is leap year");
          } else 
            System.out.println("Year is not leap year");
          
          

           sc.close();
  
         
      

    }
}
