package Day5Apna;

import java.util.Scanner;

public class while1ton {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no to be print :");
        int n=sc.nextInt();
        int i=1;
        while (i<=n){
            System.out.print(i +" ");
            i++;
        }
    }
}
