package recurrsion.java;

import java.util.Scanner;

public class sumofdigit {
    static int sum(int n){
        if (n>=0 && n<=9){
            return  n;
        }

        return sum(n/10)+n%10;
    }
    public static void main(String[] args) {
        System.out.print("enter an number to be add:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(sum(n));
    }
}
