package recursionstriver;

import java.util.Scanner;

public class printNtimesName {
    public static void printName(int i,int n){
        if( i>n) return;
        System.out.println("Amzad Khan");
        printName(i+1,n);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the value of n : ");
        int n=sc.nextInt();
        printName(1,n);
    }
}
