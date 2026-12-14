import java.util.Scanner;
public class palindrome {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        long number =sc.nextLong();
        int even=0;
        int odd=0;
        while(number>0){
            long digital=number%10;
            number=number/10;
        if(digital%2==0)
                {
                even++;
            }
            else{
                odd++;
            }

        }
        System.out.println(even);
            System.out.println(odd);
    }
}
