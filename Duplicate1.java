public class Duplicate1{
public static void main(String[] args){
int[] arr={101,205,301,205,405,101,101,501};
System.out.print("Duplicate IDs: ");
for(int i=0;i<arr.length;i++){
boolean found=false;
for(int k=0;k<i;k++){
if(arr[i]==arr[k]){
found=true;
break;
}
}
if(!found){
for(int j=i+1;j<arr.length;j++){
if(arr[i]==arr[j]){
System.out.print(arr[i]+" ");
break;
}
}
}
}
}
}