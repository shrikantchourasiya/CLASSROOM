import java.util.Scanner;
public class index8 {
        public static void main(String args[]){
            Scanner sc = new  Scanner(System.in);
        System.out.println("Enter your Number 1:");
        int num1 = sc.nextInt();
        System.out.println("Enter your number 2 :");
        int num2= sc.nextInt();
         if(num1>num2){
            System.out.println("num 1 is greatest");
         }else {
            System.out.println("num2 is greatest");
         }
         sc.close();
    }
}
