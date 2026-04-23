package Day4IfElse;

public class LargestAMongThree {
    public static void main(String[] args) {
        int a=34;
        int b=56;
        int c=2;
        if(a>b){
            if(a>c){
                System.out.println("A is greater");
            }
            else {
                System.out.println("C is Greater");
            }
        }
        else {
            if(b>c){
                System.out.println("B is greater");}
            else {
                System.out.println("C is greater");
            }
        }
    }
}
