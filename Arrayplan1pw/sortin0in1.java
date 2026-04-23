package Arrayplan1pw;

public class sortin0in1 {
    public static void main(String[] args) {
        int []arr={1,1,0,0,0,0,1,0,1,0};
        for (int i=0;i<arr.length;i++){
            for (int j=1;j<arr.length;j++){
                if(arr[j]==0){
                    //swap kar de bhai
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;

                }
                else{
                    continue;
                }
            }
        }
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}

