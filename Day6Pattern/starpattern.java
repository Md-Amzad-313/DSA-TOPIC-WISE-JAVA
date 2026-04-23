package Day6Pattern;

public class starpattern {
    public static void main(String[] args) {
        int x=5;
        for(int i=0;i<x;i++){
            for (int j=x;j>i;j--){
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
}
