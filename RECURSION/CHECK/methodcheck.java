package RECURSION.CHECK;

public class methodcheck {
    public static void amzad(){
        System.out.println("amzad is here");
    }
    public static void kela(){
        System.out.println("hii i am in kela");
    }
    public static void banana(){
        System.out.println("hii i an banana:");
        kela();
    }

    public static void run(){
        System.out.println("i am in run class:");
        banana();
        amzad();
    }
    public static void main(String[] args) {
        System.out.println("i am in main  class :   ya hoo");
        run();
    }
}
