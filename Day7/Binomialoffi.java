package Day7;

import java.util.Scanner;

public class Binomialoffi {

    public static int fact(int n){
        int fact=1;
        for (int i=1;i<=n;i++){
            fact*=i;
        }
        return fact;
    }

    public static void binomial(int a,int b){
        int factN=fact(a);
        int factR=fact(b);
        int ans=factN/(factR*fact(a-b));
        System.out.print( " binomaial of n& r is :"+ans);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter value of n :");
        int a= sc.nextInt();
        System.out.print("enter value of r :");
        int b= sc.nextInt();
        binomial(a,b);
    }
}
