package recurrsion.java;

import java.util.Scanner;

public class factorial {

    static int fact(int n){
        if(n==1||n==0){
            return 1;
        }
        else{
            return n*fact(n-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a positive integer:");
        int n=sc.nextInt();
        int x=fact(n);
        System.out.println("factorial of given no is:"+x);
    }
}
