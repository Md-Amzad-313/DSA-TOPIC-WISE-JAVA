package Day4IfElse;

import java.util.Scanner;

public class PassOrFail {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.print("enter marks of students :");
        int marks =Sc.nextInt();
        if(marks>=33){
            System.out.println("Student is paased ");
        }
        else {
            System.out.println("student is fail");
        }
    }
}
