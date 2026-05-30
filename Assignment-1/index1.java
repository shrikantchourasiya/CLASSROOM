class index1{
public static void main(String args[]){
    float[] arr = {10.5f, 20.5f,25.3f};

    float sum = 0;
    for(int i = 0; i < arr.length; i++){
        sum += arr[i];
    }
    System.out.println("Sum : "+sum);
}
}