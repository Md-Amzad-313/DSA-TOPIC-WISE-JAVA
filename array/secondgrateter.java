package array;

public class secondgrateter {

    public static int second(int []arr){
        int secondlargest=Integer.MIN_VALUE;
        int largest=Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                secondlargest=largest;
                largest=arr[i];
            }
            if(arr[i]>secondlargest && arr[i]<largest){
                secondlargest=arr[i];
            }
        }
        return secondlargest;
    }
    public static void main(String[] args) {
        int []arr={3,6,4,2,68,5,35,90};
        System.out.println(second(arr));
    }
}
