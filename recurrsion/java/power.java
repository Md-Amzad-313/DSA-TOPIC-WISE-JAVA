package recurrsion.java;

import java.util.Scanner;

public class power {

    static  int pow(int p,int q){
        if (q==0)
            return 1;
        return pow(p,q-1)*p;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter base value:");
        int p=sc.nextInt();
        System.out.print("enter exponent value:");
        int q=sc.nextInt();
        System.out.println("the value of " +p+ " raised to " + q+ " is:"+ pow(p,q));

    }
}
