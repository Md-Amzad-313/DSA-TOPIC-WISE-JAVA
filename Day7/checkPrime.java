package Day7;

import java.util.Scanner;

public class checkPrime {

    public static void prime(int n){
        boolean chekpoint=true;
        for (int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                chekpoint=false;
            }
        }
        if(chekpoint==true){
            System.out.println("prime number");
        }
        else {
            System.out.println("not prime");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number to be check :");
        int n=sc.nextInt();
        prime(n);
    }
}
