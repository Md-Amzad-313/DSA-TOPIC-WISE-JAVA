package Arrayplan1pw;

public class SORTBYnegVE {
    public static void main(String[] args) {
        int [] arr={-1,2,-4,-5,-1,3,4,5,6};
        System.out.print("orinal array is: ");
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        for (int i=0;i<arr.length;i++){
            for (int j=1;j<arr.length;j++){
               if(arr[j]<0){
                   //swap kar de bhai;
                   int temp=arr[j];
                   arr[j]=arr[j-1];
                   arr[j-1]=temp;
               }
            }
        }
        System.out.println();
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
