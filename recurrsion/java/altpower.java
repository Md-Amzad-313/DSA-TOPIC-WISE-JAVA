package recurrsion.java;

import java.util.Scanner;

public class altpower {

    static int pow(int p,int q){
        if(q==0)
            return 1;
        if(q%2==0){
            int smallans=pow(p,q/2);
            return smallans*smallans;
        }
        else{
            int small=pow(p,q/2);
            return p*small*small;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter base value:");
        int p=sc.nextInt();
        System.out.print("enter exponent value:");
        int q=sc.nextInt();

        System.out.println( "the value of "+p + " raised to "+ q + " is: "+ pow(p,q));
    }
}
