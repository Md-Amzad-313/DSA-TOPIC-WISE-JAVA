package Day9Array1;

public class linearSearch {

    public static int targetfind(int arr[],int target){
        int i=0;
        while (i<arr.length){
            if (arr[i]==target){
                return i;
            }
            i++;

        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8};
        int target=15;
        int ans=targetfind(arr,target);
        if(ans==-1){
            System.out.println("target not found in array");
        }
        else System.out.println("target index is at :"+ans);

    }
}
