package array;

import java.util.Scanner;

public class revision {
    public static int secondlargest(int arr[]){
        int largest=Integer.MIN_VALUE;
        int seclargest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                seclargest=largest;
                largest=arr[i];
            }
            if(arr[i]>seclargest && arr[i]<largest){
                seclargest=arr[i];
            }
        }
        return seclargest;
    }
    public static int getMax(int arr[]){
        int max=Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++){
            if (arr[i]>max){
                max=arr[i];
            }
        }return max;
    }
    public static int getMin(int arr[]){
        int min=Integer.MAX_VALUE;
        for (int i=0;i<arr.length;i++) {
            if(arr[i]<min){
                min=arr[i];
            }
        } return min;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size of the array: ");
        int n=sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter " +n+" element of array");
        for( int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("element of this array is :");
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println("Maximum element of this array is :"+getMax(arr));
        System.out.println("Minimum element of this array is :"+getMin(arr));
        System.out.println("Minimum element of this array is :"+secondlargest(arr));


    }

}
