import java.util.Scanner;
public class index33 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter Number 1 = ");
          int a= sc.nextInt();
          System.out.println("Enter Number 2= ");
          int b = sc.nextInt();
          System.out.println("Before Swapping : \n" +  " a = " + a +" b = "+ b);
          
          a = a ^ b;
          b = a ^ b;
          a = a ^ b;
          System.out.println("After Swapping : \n" +  " a = "  + a + " b ="+ b);

          

           sc.close();
  
         
      

    }
}
