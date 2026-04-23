package Day7;

import java.util.Scanner;

public class binory_todecimal {
    public static void bintodec(int n){
        double dec=0;
        int power=0;
        while (n!=0){
            int ld=n%10;
            dec=dec+ld*(Math.pow(2,power));
            n=n/10;
            power++;
        }
        System.out.println(dec);
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("enter binory number :");
        int n=sc.nextInt();
        bintodec(n);
    }
}
