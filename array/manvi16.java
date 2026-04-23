package array;

import java.util.Scanner;

public class manvi16 {
    public static void main(String[] args) {
        System.out.println("enter size of the array:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        int [] arr=new int[n];
        System.out.println("enter emelents of array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("length of thisd array is:");
        for(int i=0;i<5;i++){
            System.out.println("*");
        }

    }
}
