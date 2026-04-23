package array;

import java.util.Scanner;

public class min_element {

    public static int min(int[] arr){
        int n=arr.length;
        int min=Integer.MAX_VALUE;
        for (int i=0;i<n;i++){
            if(min>arr[i]){
                min=arr[i];

            }

        }

        return min;
    }

    public static void main(String[] args) {
        System.out.print("enter size of your array: ");
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter "+ n + " positive  element of array ");
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.print("min no is: "+min(arr));
    }
}
