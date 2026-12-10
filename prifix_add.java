

class Prifixsum_add{
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        int[] prifixsum=new int[arr.length];
        prifixsum[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prifixsum[i]=prifixsum[i-1]+arr[i];
        }
        for (int i = 0; i< arr.length; i++) {
            System.out.print(prifixsum[i]); 
        }
        int k=2;
        System.out.println(arr[2]);
        
    }
}