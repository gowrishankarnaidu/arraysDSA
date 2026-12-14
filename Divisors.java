import  java.util.Scanner;
public class Divisors {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        int temp=number;
        int sum=0;
       
        int n=1;
    while(number>0){
         int fact=1;
        int digital=number%10;
        number=number/10;
        for(int i =1 ;i <=digital; i++){
            fact=(fact*i);   

        }
        sum=sum+fact;

    }
    System.out.println(sum);
    if(sum==temp){
        System.out.println("is a perfect number");
            }
        else  {  
        System.out.println("is not perfect number ");
        }
            }
}
    

