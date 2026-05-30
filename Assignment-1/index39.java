import java.util.Scanner;
public class index39{
        public static void main(String args[]) {
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter marks of Maths");
          int m = sc.nextInt();
          System.out.println("Enter marks of Biology");
          int b = sc.nextInt();;
          System.out.println("Enter marks of Computer");
          int  C= sc.nextInt();;
          System.out.println("Enter marks of Physics");
          int p = sc.nextInt();;
          System.out.println("Enter marks of Chemistry");
          int c = sc.nextInt();
          int total = m + b + C + p + c;
          double per = total/5; //  total number = 500
          String division;
          if(per >= 90){
            division = "A";
            
          }  else if ( per >=80) {
             division = "B";
          } else if (per >= 70 ) {
            division = "C";
          } else if (per >= 60) {
            division = "D";
          } else if (per >= 40){
            division = "E";
          } else {
            division = "f";
          }
          System.out.println("\n======== MARKSHEET ============");
          System.out.println("Subject 1 : "+m);
          System.out.println("Subject 2 :"+b);
          System.out.println("Subject 3 : "+C);
          System.out.println("Subject 4 : "+p);
          System.out.println("Subject 5 :"+c);

          System.out.println("----------------------------------");
          System.out.println("Total Marks    :  "+ total + "/500");
          System.out.println("Percentage   : "+ per + "%");
          System.out.println("Division/Result  : "+division);

           System.out.println("=============== =================");
           sc.close();
  
        
            sc.close();
          

    }
}
