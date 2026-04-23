package Day5Apna;

import java.util.Scanner;

public class Sum1ton {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter no to be add :");
        int n=sc.nextInt();
        int i=0;
        int sum=0;
        while (i<=n){
            sum+=i;
            i++;
        }
        System.out.println("sum is :"+ sum);
    }
}
