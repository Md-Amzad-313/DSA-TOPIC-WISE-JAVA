package Day4IfElse;

import java.util.Scanner;

public class weekNo {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("enter no of day :");
        int day=sc.nextInt();
        switch (day){
            case 1:
                System.out.println("monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
            case 3:
                System.out.println("Wednusday");
                break;
            case 4:
                System.out.println("thursday");
                break;
            case 5:
                System.out.println("friday");
                break;
            case 6:
                System.out.println("saturday");
                break;
            case 7:
                System.out.println("sunday");
                break;
            default:
                System.out.println("please type between 1-7 no");
                break;
        }

    }
}
