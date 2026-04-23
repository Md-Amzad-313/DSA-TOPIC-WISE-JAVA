package basicsofjava;
import java.util.Scanner;
public class checkeven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enetr value of x:");
        int x= sc.nextInt();
        if(x%2==0){
            System.out.println("x is even");

        }
        else{
            System.out.println("x is odd");
        }
    }
}
