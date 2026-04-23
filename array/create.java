package array;

import java.util.Scanner;

public class create {

    //normally

//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.print("enter size of the array :");
//        int n=sc.nextInt();
//        int []arr=new int[n];
//        System.out.println("enter "+n+" elements of array :");
//        for (int i=0;i<n;i++){
//            arr [i]=sc.nextInt();
//
//        }
//        int max=Integer.MIN_VALUE;
//        for (int i=0;i<arr.length;i++){
//            if(arr[i]>max){
//                max=arr[i];
//            }
//        }
//        System.out.println("maximum element of array is :"+max);
//
//    }
    public static  int max(int arr[]){
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        for (int i=0;i<n;i++){
            if (arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }

    public static int min( int arr[]){
        int min=Integer.MAX_VALUE;
        for (int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of the array :");
        int n=sc.nextInt();
        int [] arr=new int[n];
        System.out.println("enter "+n+ "elements of the array :");
        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("max element of the array is :" + max(arr));
        System.out.println("min element of the array is :" + min(arr));

    }
}
