package Day9Array1;

public class ReverseOptimized {
    public static void main(String[] args) {
        int []arr={2,4,6,8,10};
        System.out.print("array without reverse is :");
        for (int value : arr) {
            System.out.print(value+" ");
        }
        int start=0;
        int end=arr.length-1;
        while (start!=end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
        System.out.println();
        System.out.print("array after reverse is :");
        for (int value : arr) {
            System.out.print(value+" ");
        }

    }
}
