package array;
import java.util.Scanner;
public class lineasearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no of elements :");
        int n= sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter elements of array:");
        for (int i=0;i<arr.length;i++){
            arr[i]= sc.nextInt();
        }
//        int arr[]={2,10,15,34,54};
        System.out.println("enter no to be search:");
        int  key= sc.nextInt();
        int z=0;
        for (int i=0;i<arr.length;i++){
            if(key==arr[i]){
                 z=1;
            }

        }
        if( z==1){
            System.out.println("present in array");
        }
        else{
            System.out.println("not present in aray");
        }
    }
}
