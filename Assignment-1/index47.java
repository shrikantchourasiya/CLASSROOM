import java.util.Scanner;
public class index47 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter total classes held:");
          int  held =  sc.nextInt();
           System.out.println("Enter classes attended : ");
          int attended =  sc.nextInt();

          double attendence = (attended * 100.0) / held;
          System.out.println("Attendence Percentange =  " + attendence + "%");
          
        
          
     if (attendence >=75) {
      System.out.println("Student is allowed to sit in the exam.");
    }
  else {
     System.out.println("Student is NOT allowed to sit in the exam" );       
  }    
         sc.close();
  
     }
}
