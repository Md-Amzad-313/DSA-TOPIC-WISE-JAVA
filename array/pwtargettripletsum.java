package array;

import java.util.Scanner;

public class pwtargettripletsum {

    public static int pairsum(int[] arr,int target){
        int n=arr.length;
        int ans=0;
        for (int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for (int k=j+1;k<n;k++){
                    if(arr[i]+arr[j]+arr[k]==target){
                        ans++;
                    }
                }
            }
        }
        return ans;
    }


    public static void main(String[] args) {
        System.out.println("enter size of your array: ");
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter "+ n + " element of array");
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter your target: ");
        int target=sc.nextInt();
        System.out.println( "total possible way of getting sum equal to "+target+" is: "+pairsum(arr,target));

    }

}
