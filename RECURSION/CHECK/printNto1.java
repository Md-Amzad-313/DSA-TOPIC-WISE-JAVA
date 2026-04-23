package RECURSION.CHECK;

import java.util.Scanner;

public class printNto1 {

    public static int number(int n){
        if(n==0) return 1;
        System.out.print(n+" ");
        number(n-1);
        return 1;
    }
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.print("enter any integer: ");
        int n= Sc.nextInt();
        number(n);
    }
}
