package basicsofjava;
import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter a number:");
        int n=sc.nextInt();
        int temp=n,digit,rev=0;
        while(n>0){
            digit=n%10;
            rev=(rev*10)+digit;
            n/=10;
        }
        if(temp==rev){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
}
