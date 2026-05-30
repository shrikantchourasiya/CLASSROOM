import java.util.Scanner;
public class index9 {
        public static void main(String args[]){
            Scanner sc = new  Scanner(System.in);
        System.out.println("Enter product name:");
        String pname = sc.next();
        System.out.println("Enter price of product:");
        double price= sc.nextDouble();
        double discount;
         if(price > 2000){
            discount = price * 0.10;
         }else {
            discount = price * 0.07;
         }
          System.out.println("Enter Product name");
           System.out.println("Enter price of product:");
            System.out.println("Discount :" + discount);
             System.out.println(" final Price :" + (price - discount));
             sc.close();
    }
}
