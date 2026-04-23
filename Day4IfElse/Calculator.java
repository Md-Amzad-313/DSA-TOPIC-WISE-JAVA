package Day4IfElse;

public class Calculator {
    public static void main(String[] args) {
        int a=34;
        int b=4;
        char opt='/';
        switch (opt){
            case '+' ->{
                System.out.println(a+b);
            }
            case '-' ->{
                System.out.println(a-b);
            }
            case '*'->{
                System.out.println(a*b);

            }
            case '/'->{
                System.out.println(a/b);
            }
            case '%'->{
                System.out.println(a%b);
            }
            default -> {
                System.out.println("no opertor match here");
            }


        }

    }
}
