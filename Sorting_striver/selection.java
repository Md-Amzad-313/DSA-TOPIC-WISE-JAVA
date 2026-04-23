package Sorting_striver;

import java.util.Scanner;

public class selection {
    public static void sortselection(int [] arr){
        for (int i=0;i<arr.length;i++){
            for (int j=i; j<arr.length-1;j++){
                int min=arr[i];
                if(arr[j]<arr[i]){
                    int temp=min;
                    min=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for (int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size of the array: ");
        int n=sc.nextInt();
        int [] arr=new int[n];
        System.out.println("enter the elements of array: ");
        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println();
        System.out.println("enter the elements of array :");
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
        sortselection(arr);
    }

}
