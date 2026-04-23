package basicsofjava;
import java.util.Scanner;
public class percentage {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter radius:");
        int r= sc.nextInt();
        double pi=3.14;
        double area=pi*r*r;

        System.out.println("your area="+area);

    }
}
