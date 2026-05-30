import java.util.Scanner;
public class index21 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Length of Rectanngle :");
        int l = sc.nextInt();
        System.out.println("Enter Breadth of Rectanngle :");
        int b = sc.nextInt();
        if ( l == b) {
         System.out.println("it is a square");
        }else {
            System.out.println("it is not a square");
        }
        sc.close();
        

    }
    
}
