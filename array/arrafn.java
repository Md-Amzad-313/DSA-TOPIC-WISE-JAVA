package array;

public class arrafn {
    public static void update(int arr[],int notchangeble){
        for (int i=0;i<arr.length;i++){
            arr[i]+=1;
            System.out.println(" "+arr[i]);
        }


    }
    public static void main(String[] args) {
        int arr[]={34,56,78,90};
        System.out.print("array before updating:");
        for (int i=0;i<arr.length;i++) {
            System.out.print(" " + arr[i]);}
            System.out.println();
        System.out.print("array after updating:");

int notchangeble=6;
        update(arr,notchangeble);
        System.out.println(notchangeble);



    }
}
