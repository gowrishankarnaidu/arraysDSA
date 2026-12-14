
import java.util.Scanner;

class SumDigits{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number");
        int number =sc.nextInt();
        while(number>=10){
            int sum=0;
            while(number>0)
            {
                int digital=number%10;
                sum=sum+digital;
                number=number/10;
            }
            number =sum;
        }
        System.out.println(number);


    }
}