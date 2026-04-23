package Day6Pattern;

public class characterPattren {
    public static void main(String[] args) {
        int x=4;
        char ch='A';
        for (int i=0;i<x;i++){
            for (int j=0;j<=i;j++){
                System.out.print(ch+" ");
                ch++;
            }
            System.out.println();
        }
    }
}
