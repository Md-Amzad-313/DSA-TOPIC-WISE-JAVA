package recurrsion.java;

import java.util.Scanner;

public class decreasing {

    static void decreasing(int n){
        if(n==1){
            System.out.println(" "+1);
            return;
        }

        System.out.print(" "+n);
        decreasing(n-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number from  print:");
        int n=sc.nextInt();
        System.out.println("your decreasing number is :");
        decreasing(n);
    }
}
