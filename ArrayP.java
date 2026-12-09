import java.util.Scanner;
class ArrayP{
    public static void main(String[] args) {   //TC is O(n)
        Scanner sc=new Scanner(System.in);      //Sc is O(1)
        int[] arr=new int[5];
        for(int i=0;i<5;i++){
             arr[i]=sc.nextInt();
        }
        System.out.println("output :");
        for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]);
        }
        }

    }
