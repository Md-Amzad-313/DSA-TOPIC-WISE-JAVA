package array;

import java.util.Scanner;

public class first_repeatinv {

    public static int repeat(int[]arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    return arr[i];
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println("enter size of your array: ");
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter "+ n + "positive  element of array");
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int rep=repeat(arr);
        if(rep==-1){
            System.out.println("there is no any repeating no exist!!");
        }
        else{
            System.out.println("first repeating no is: "+rep);
        }
        //System.out.println("first repeating no is: "+repeat(arr));
    }
}
