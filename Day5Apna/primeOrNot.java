package Day5Apna;

import java.util.Scanner;

public class primeOrNot {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter no to be check :");
        int n=sc.nextInt();
        int x=0;
        for( int i=2;i<n/2;i++){
            if(n%i==0){
                x=1;
            }
        }
        if(x==1){
            System.out.println("given Number is not prime");

        }
        else {
            System.out.println("given number is Prime");
        }

    }
}
