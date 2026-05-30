import java.util.Scanner;
public class index22 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter marks of Maths");
          int m = sc.nextInt();
          System.out.println("Enter marks of English");
          int e = sc.nextInt();;
          System.out.println("Enter marks of Hindi");
          int h = sc.nextInt();;
          System.out.println("Enter marks of Physics");
          int p = sc.nextInt();;
          System.out.println("Enter marks of Chemistry");
          int c = sc.nextInt();
          int total = m + e + h + p + c;
          double per = total/5; //  total number = 500
          String division;
          if(per > 80){
            division = "A";
            
          }  else if ( per > 60) {
             division = "B";
          } else if (per > 50 ) {
            division = "C";
          } else if (per > 45) {
            division = "D";
          } else if (per > 25){
            division = "E";
          } else {
            division = "f";
          }
          System.out.println("\n======== MARKSHEET ============");
          System.out.println("Subject 1 : "+m);
          System.out.println("Subject 2 :"+e);
          System.out.println("Subject 3 : "+h);
          System.out.println("Subject 4 : "+p);
          System.out.println("Subject 5 :"+c);

          System.out.println("----------------------------------");
          System.out.println("Total Marks    :  "+ total + "/500");
          System.out.println("Percentage   : "+ per + "%");
          System.out.println("Division/Result  : "+division);

           System.out.println("=============== =================");
           sc.close();
  
         
      

    }
}
