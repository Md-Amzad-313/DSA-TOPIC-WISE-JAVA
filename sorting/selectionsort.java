package sorting;

import java.util.Scanner;

public class selectionsort {
//    static void sort(int []arr){
//        for (int i=0;i<arr.length;i++){
//            for (int j=i;j<arr.length-1;j++){
//                if(arr[i]>arr[j+1]){
//                    int temp=arr[i];
//                    arr[i]=arr[j+1];
//                    arr[j+1]=temp;
//                }
//            }
//        }
//        for (int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }
//    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of array: ");
        int n=sc.nextInt();
        int [] arr=new int[n];
        System.out.println("enter "+ n +" elements of array: ");
        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("element of the array is: ");
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("sorted array is: ");
        for (int i=0;i<arr.length;i++){
            for (int j=i;j<arr.length-1;j++){
//                int min=arr[i];
                if(arr[i]>arr[j+1]){
                    int temp=arr[i];
                    arr[i]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

//        sort(arr);
        }

    }

