import java.util.Scanner;
public class index23 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  Age of 1st person  :");
        int a = sc.nextInt();
        System.out.println("Enter age of 2nd Person:");
        int b = sc.nextInt();
        System.out.println("Enter age of 3rd Person:");
        int c= sc.nextInt();
        

        if ( a >= b && a >= c) 
         System.out.println(" oldest = "+a);
        else if ( b >= a && b >= c) 
            System.out.println(" oldest = "+b);
         else 
            System.out.println("oldest "+c);

          if ( a <= b && a <= c) 
         System.out.println(" youngest = "+a);
        else if ( b <= a && b <= c) 
            System.out.println(" youghest = "+b);
         else 
            System.out.println("yougest =  "+c);

        
        sc.close();
        

    }
    
}
