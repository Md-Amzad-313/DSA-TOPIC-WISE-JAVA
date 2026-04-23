package striverDSA.basicmath;

import java.util.Scanner;

public class countdigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number: ");
        int n=sc.nextInt();
        int count=0;
        while(n>0){
            n=n/10;
            count++;
        }
        System.out.println("count of given digit is: "+count);
    }
}
