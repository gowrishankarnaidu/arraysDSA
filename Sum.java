import java.util.Scanner;
public class Sum {
public static void main(String[] args) {        //tc is O(n)
                                                //sc is O(1)
    Scanner sc=new Scanner(System.in);
    int[] arr=new int[5];
    int sum=0;
    for (int i = 0; i <arr.length; i++) {
        arr[i]=sc.nextInt();
        sum=sum+arr[i];
    }
    System.out.println(sum);
}
}
