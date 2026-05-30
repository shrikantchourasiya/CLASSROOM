import java.util.Scanner;
public class index46 {
        public static void main(String args[]){
          Scanner sc  = new Scanner(System.in);
          System.out.println("Enter age : ");
          int  age =  sc.nextInt();
           System.out.println("Enter gender (M/F) : ");
          char  gender =  sc.next().charAt(0);
          System.out.println("Enter Marital Status (Y/N) : ");
          char  maritalStatus=  sc.next().charAt(0);
        
          
  if  ( gender == 'F' || gender == 'f'){
    System.out.println("Place of Service : Urban Areas Only");
  }
  else if (gender == 'M' || gender == 'm' ) {
    if (age > 20 && age <= 40){
      System.out.println("Place of Service Anywhere");
    }
    else if (age > 40 && age <= 60){
      System.out.println("Place of service : Urban Areas Only");
    }
    else {
      System.out.println("ERROR");
    }
  } 
  else {
     System.out.println("Invalid gender" );       
  }    
         sc.close();
  
     }
}
