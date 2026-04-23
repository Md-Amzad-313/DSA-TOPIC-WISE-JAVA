package Day7;

import java.util.Scanner;

public class Decimal_toBIn {

    public static void dectobin(int n){
        int power=0;
        int binnum=0;
        while (n>0){
            int rem=n%2;
            binnum=binnum+rem*(int)(Math.pow(10,power));
            n=n/2;
            power++;
        }
        System.out.println(binnum);
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("enter decimal number :");
        int n=sc.nextInt();
        dectobin(n);
    }
}
