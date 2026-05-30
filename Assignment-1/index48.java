import java.util.Scanner;
public class index48 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter a number : :");
          int  num =  sc.nextInt();

          if (num < 0){
            num = -num;
          }
          System.out.println("Absolute value = " + num);
           
         sc.close();
  
     }
}
