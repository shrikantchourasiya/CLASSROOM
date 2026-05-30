import java.util.Scanner;
public class index42 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter a angle 1 of traingle : ");
          int a =  sc.nextInt();
          System.out.println("Enter a angle 2 of traingle : ");
          int b =  sc.nextInt();
         System.out.println("Enter a angle 3 of traingle : ");
          int c  =  sc.nextInt();
          int sum = a + b + c;
         
         
          if (sum == 180  ){
  
            System.out.println(" Triangle is valid "  );
          } else {
            
            System.out.println( " triangle is not valid");
          }

           sc.close();
  
         
      

    }
}
