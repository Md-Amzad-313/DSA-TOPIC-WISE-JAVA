package Day5Apna;

import java.util.Scanner;

public class questionOnBreak {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        for (int i=0;i<20;i++){
            int k=sc.nextInt();
            if(k==10){
                break;
            }
        }
        System.out.println("You are out from loop");
    }
}
