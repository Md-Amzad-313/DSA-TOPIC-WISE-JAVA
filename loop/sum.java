package loop;
import java.util.Scanner;
public class sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n,i,sum=0;
        System.out.println("enter value of n:");
        n= sc.nextInt();
        for (i=1;i<=n;i++){
            sum+=i;

        }
        System.out.println("the sum is :"+sum);




    }
}
