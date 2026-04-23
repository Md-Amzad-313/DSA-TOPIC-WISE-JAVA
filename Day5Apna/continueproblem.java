package Day5Apna;

import java.util.Scanner;

public class continueproblem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the Number :");
        do{
            int x=sc.nextInt();
            if(x%10==0){
                System.out.println("this is pass value");
                continue;
            }

            System.out.println(x+" ");
        }while (true);
    }
}
