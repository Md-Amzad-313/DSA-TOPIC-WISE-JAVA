package strimg;

public class comparision {
    public static void main(String[] args) {
        String str1="amzad";
        String str2="amzad";
       String str3=new String("amzad");
       if (str3==str1){
           System.out.println("true");
       }
       else {
           System.out.println("false");
       }
       if (str1.equals(str3)){
           System.out.println("true");
       }

    }
}
