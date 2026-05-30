public class index3 {
    public static void main(String args[]){
       int a = 25;
       int b = 49;
       int c = 60;
       if(a >= 20 && a < b && a < c){
        System.out.println(a + " is greater than or equal to 20 and less than other numbers.");
       } else if (b >= 20 && b < a && b < c) {
         System.out.println(b + " is greater than or equal to 20 and less than other numbers.");
       } else if (c >= 20 && c < a && c < b) {
        System.out.println(c + " is greater than or equal to 20 and less than other numbers.");
       } else {
        System.out.println("no number is satisfies the condition");
       }
    }
}
