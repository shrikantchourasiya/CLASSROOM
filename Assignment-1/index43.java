import java.util.Scanner;
public class index43 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter side 1 of traingle : ");
          int a =  sc.nextInt();
          System.out.println("Enter a side  2 of traingle : ");
          int b =  sc.nextInt();
         System.out.println("Enter a side 3 of traingle : ");
          int c  =  sc.nextInt();
          
         if ( a == b && b == c ){
            
            System.out.println( " triangle is equilateral triangle.");
          } 
         
         else  if (a == b ||a==c || b == c ){
  
            System.out.println(" Triangle is isosceles Trianle"  );
          } else 
            System.out.println(" triangle is Scalene Triangle.");

           sc.close();
  
         
      

    }
}
