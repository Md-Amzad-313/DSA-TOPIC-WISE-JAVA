package Day5Apna;

import java.util.Scanner;

public class printSquare {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter no to be print :");
        int n=sc.nextInt();
        for (int i=1;i<=n;i++){
            System.out.print(i*i+ " ");
        }
    }
}
