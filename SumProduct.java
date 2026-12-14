public class SumProduct {
    public static void main(String[] args) {
    int number=1119;
    int sum=0;
    int product=1;
    while(number>0){
        int digital=number%10;
        sum=sum+digital;
        product=product*digital;
        number=number/10;
    }
    System.out.println(sum);
    System.out.println(product);
    }
}
