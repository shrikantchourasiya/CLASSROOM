import java.util.Scanner;
public class index28 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter the character");
          char ch= sc.next().charAt(0);
      switch (ch) {
        case 'a' :
          System.out.println("character is vowel");
          break;
         case 'e' :
          System.out.println("character is vowel");
          break;
           case 'i' :
          System.out.println("character is vowel");
          break;
          case 'o' :
          System.out.println("character is vowel");
          break;
           case 'u' :
          System.out.println("character is vowel");
          break;
           default :
          System.out.println("character is consonant");
          break;

      }
                   sc.close();
  
         
      

    }
}
