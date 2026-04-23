package Day9Array1;

public class LargestINarray {

    public static int findLargest(int []arr){
        int max=Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++){
            if (arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int arr[]={2,3,45,66,76,4,35,24,784,90};
        System.out.println( "Maximum number in array is :"+findLargest(arr));
    }
}
