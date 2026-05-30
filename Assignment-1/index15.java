public class index15{
        public static void main(String args[]){
       int  a  = 22;
       int b = 33;
       System.out.println("before swapping: \na = " + a + "\nb = " + b ); 

     //  a = a + b;
     //  b  = a- b;
     //  a = a- b;
     
   //  a = a*b;
   //  b = a/b;
   //  a = a/b;

   a = a ^ b;
   b = a ^ b;
   a = a ^ b;

       System.out.println("after Swapping: \na = " + a +" \nb = " + b); 

    }
}
