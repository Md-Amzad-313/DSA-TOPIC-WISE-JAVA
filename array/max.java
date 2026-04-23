package array;

import java.util.Scanner;

public class max {

    public static int max(int[] arr){
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        for (int i=0;i<n;i++){
            if(max<arr[i]){
                max=arr[i];

            }
            if (arr[i]==max){
                arr[i]=-1;
            }
        }

        return max;
    }
        public static void main(String[] args) {
            System.out.println("enter size of your array: ");
            Scanner sc=new Scanner(System.in);
            int n= sc.nextInt();
            int[] arr=new int[n];
            System.out.println("enter "+ n + "positive  element of array");
            for (int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            System.out.println("max no is: "+max(arr));
        }
}
