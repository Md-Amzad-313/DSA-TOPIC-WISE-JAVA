package Day4IfElse;

import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter value of a :");
        int  a= sc.nextInt();
        if(a%2==0){
            System.out.println("A is even");
        }
        else {
            System.out.println(" A is odd");
        }
    }
}
