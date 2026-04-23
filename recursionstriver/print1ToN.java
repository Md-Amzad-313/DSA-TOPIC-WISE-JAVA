package recursionstriver;

import java.util.Scanner;

public class print1ToN {
    public static int  printn(int n){
        if(n==0) return 1;
        printn(n-1);
        System.out.print(n +" ");
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of n :");
        int n= sc.nextInt();
        printn(n);
    }
}
// tme complexity = o(n)
//space complexity = o(n)