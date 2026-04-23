package basicsofjava;
import java.util.Scanner;
public class rectangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter length of rectangle:");
        int l= sc.nextInt();
        System.out.println("enter breath of rectangle:");
        int b= sc.nextInt();
        float a=l*b;
        float p=2*(l+b);
        if(a>p){
            System.out.println("area is greater");
        }
        else{
            System.out.println("perimeter is grstre");
        }

    }
}
