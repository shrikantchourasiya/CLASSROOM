import java.util.Scanner;
public class index34 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter Number 1 = ");
          int a= sc.nextInt();
          System.out.println("Enter Number 2 = ");
          int b = sc.nextInt();
          System.out.println("Enter Number 3 = ");
          int c= sc.nextInt();
          if ( a > b &&  a > c){
            System.out.println("Number 1 is greatest :  " +a);
          } else if  (b > a && b > c){
            System.out.println("Number 2 is Greatest : " +b);
          } else 
            System.out.println("Number 3 is greatest: "+c);
         
    sc.close();
  
           }
}
