package Day4IfElse;

import java.util.Scanner;

public class IncomeTaxcalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter sallery in ruppes:");
        int sallery=sc.nextInt();
        if(sallery<500000){
            System.out.println("you dont have to paid any tax ");            System.out.println();
        } else if (sallery>=500000 && sallery< 1000000) {
            int tax=(sallery*20)/100;
            System.out.println("tax you have to pay is :"+ tax);

        }
        else{
            int tax=(sallery*30)/100;
            System.out.println("you have to pay tax :"+ tax);
        }
    }
}
