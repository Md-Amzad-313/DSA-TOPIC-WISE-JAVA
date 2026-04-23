package Arrayplan1pw;

public class ReversingArray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        System.out.print("Original array is: ");
        displayArray(arr);
        System.out.println();
        System.out.print("reverse of array is: ");
        ReverseArr(arr);
        displayArray(arr);
    }
    static void ReverseArr(int[] brr) {
        int start = 0;
        int end = brr.length - 1;
        while (start < end) {
            int temp = brr[start];
            brr[start] = brr[end];
            brr[end] = temp;
            start++;
            end--;
        }
    }
    static void displayArray(int []arr){
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

}
