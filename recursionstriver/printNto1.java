package recursionstriver;

import java.util.Scanner;

public class printNto1 {
    public static int printnat(int n){
        if(n==0) return 1;
        System.out.print(n +" ");
        printnat(n-1);
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number from print: ");
        int n=sc.nextInt();
        printnat(n);
    }
}
