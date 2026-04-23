package Day5Apna;

public class RiverseGivenno {
    public static void main(String[] args) {
        int n=1234;
        int num=0;
        while(n>0){
            int r=n%10;
            num=num*10+r;
            n=n/10;
        }
        System.out.println(num);
    }
}
