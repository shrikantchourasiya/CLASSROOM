import java.util.Scanner;
public class index41 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter a number : ");
          int num  =  sc.nextInt();
         
          if ( num % 5 == 0 && num % 11 == 0 ){
  
            System.out.println(num +" is divisble by both 5 and 11. "  );
          } else {
            
            System.out.println(num + " is not divisble by both 5 and 11");
          }

           sc.close();
  
         
      

    }
}
