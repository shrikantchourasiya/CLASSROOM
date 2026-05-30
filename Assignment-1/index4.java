public class index4 {
    public static void main(String args[]){
        double sales = 15000;
        double bonus;
        if(sales > 10000){
            bonus = sales * 0.20;
            System.err.println("Eligible for Bonus");
            System.out.println("Bonus : " +bonus);
        } else{
            System.out.println("Not Eligible for Bonus");
        }
    }
}
