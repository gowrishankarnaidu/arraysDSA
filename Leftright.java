class Leftright{
    public static void main(String[] args) {
        int[] arr={1,1,1,1,5,2,2};
        int len =arr.length;
        int povit=-1;
        for (int k = 1; k <len-2; k++) {
            int leftsum=0;
            int rightsum=0;
            povit =k;
            for (int i = 0; i <len; i++) {
                if(i<povit){
                    leftsum=leftsum+arr[i];
                }else if(i>povit){
                    rightsum=rightsum+arr[i];

                }
            }
        }
    }
}
