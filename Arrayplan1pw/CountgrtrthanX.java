package Arrayplan1pw;

import java.util.Scanner;

public class CountgrtrthanX {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("enter size of the array: ");
        int n=Sc.nextInt();
        int [] arr=new int[n];
        System.out.println("enter " +n+" element of the array:");
        for(int i=0;i<arr.length;i++){
            arr[i]=Sc.nextInt();
        }
        System.out.println("enter comparing no: ");
        int x=Sc.nextInt();
        int count=0;
        for (int i=0;i<arr.length;i++){
            if(arr[i]>x){
                count++;
            }
        }
        System.out.println("total no is: "+count);

    }
}
