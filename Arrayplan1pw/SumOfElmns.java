package Arrayplan1pw;

import java.util.Scanner;

public class SumOfElmns {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("enter size of the array: ");
        int n=Sc.nextInt();
        int [] arr=new int[n];
        System.out.println("enter " +n+" element of the array:");
        for(int i=0;i<arr.length;i++){
            arr[i]=Sc.nextInt();
        }
        int sum=0;
        for (int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.print("total sum 0f array is: "+sum);
    }
}
