package Arrayplan1pw;

public class CopyArrayinOther {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        int []brr=new int[arr.length];
        for (int i=arr.length-1;i<=0;i--){
            for (int j=0;j<brr.length;j++){
                brr[j]=arr[i];
            }
        }
        System.out.print("old array is :");
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
        System.out.println();
        System.out.println("new array is: ");
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
}
