

class Suffix_last{
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        int[] Sufixsum=new int[arr.length];
        Sufixsum[arr.length-1]=arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
            Sufixsum[i]=Sufixsum[i+1]+arr[i];
        }
        for (int i = 0; i< arr.length; i++) {
            System.out.println(Sufixsum[i]); 
        }

        System.out.println("sum of suffix from last");
        int k=3;
        System.out.println(Sufixsum[k]-Sufixsum[Sufixsum.length-1]);
    }
}
