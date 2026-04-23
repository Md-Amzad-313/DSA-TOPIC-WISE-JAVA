package Day7;

public class primesInRange {
    public static boolean prime(int n){
        if(n==2)
            return true;
        for (int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }

        }
        return true;
    }

    public static  void taotalprime(int n){
        int count=0;
        for (int i=2;i<=n;i++) {
            if (prime(i)) {
                System.out.print(i + " ");
                count++;
            }
        }
        System.out.println();
        System.out.println("total  "+count+" prime number :");
    }
    public static void main(String[] args) {
        taotalprime(5);
    }
}
