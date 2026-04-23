package Day7;


public class callByValue {

    public static void swap(int a,int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println("a,b :"+a+","+ b);
    }
    public static void main(String[] args) {
        int a=4;
        int b=5;
        System.out.println("a,b :"+a+","+ b);
        swap(a,b);                             // call by value hua hai
        System.out.println("a,b :"+a+","+ b);

    }
}
