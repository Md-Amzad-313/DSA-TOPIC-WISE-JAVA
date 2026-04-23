package Day9Array1;

public class BInorySearch {
    public static int getTarget(int []arr,int key){
        int start=0;
        int end=arr.length-1;
        while (start<=end){
            int mid=(start+end)/2;
            if(arr[mid]==key){
                return mid;
            }
            else if(arr[mid]>key){
                end=mid-1;
            }
            else {
                start=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int []arr={2,3,4,5,6,7,8,9};
        int key=33;
        int ans=getTarget(arr,key);
        if(ans==-1){
            System.out.println("element not found");
        }
        else {
            System.out.println("element is at :"+ans);
        }
    }
}
