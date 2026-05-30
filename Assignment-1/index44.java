import java.util.Scanner;
public class index44 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter quantity: ");
          int quantity =  sc.nextInt();
          
          int unitPrice = 100;
          double totalCost = quantity * unitPrice;
         if ( totalCost > 1000 ){
          totalCost = totalCost - (totalCost * 0.10); // 10% discount
            
          } 
         
        System.out.println("Total Cost = Rs. " + totalCost);

           sc.close();
  
         
      

    }
}
