import java.util.Scanner;
public class index40 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter Cost price = ");
          int a =  sc.nextInt();
          System.out.println("Enter selling price =  ");
          int b = sc.nextInt();
          int profit , loss;
         
          if ( a > b ){
          loss = a - b;
            System.out.println("Loss = "  + loss);
          } else {
            profit = b - a;
            System.out.println("Profit = " + profit);
          }

           sc.close();
  
         
      

    }
}
