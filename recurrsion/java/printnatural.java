package recurrsion.java;

import java.util.Scanner;

public class printnatural {

    static void increasing(int n){
        if( n==1){
            System.out.print(1);
            return;
        }
        increasing(n-1);
       System.out.print(" "+n);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int n=sc.nextInt();
        increasing(n);
    }
}
