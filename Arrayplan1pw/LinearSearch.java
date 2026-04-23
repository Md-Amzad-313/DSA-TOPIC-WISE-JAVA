package Arrayplan1pw;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.println("enter size of the array: ");
        int n = Sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter " + n + " element of the array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Sc.nextInt();
        }
        System.out.println("enter no tio be search: ");
        int x=Sc.nextInt();
        boolean flag=false;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==x){
                flag=true;
            }
        }
        if (flag==true){
            System.out.println("present in array");
        }
        else System.out.println("not present in array");
    }
}
