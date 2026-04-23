public class loading{
    public static void main(String[] args) {
        calculator calc=new calculator();
        System.out.println(calc.sum(1,2));
        System.out.println(calc.sum((float)1,(float)2));
        System.out.println(calc.sum(1,2,3));
    }

}




class calculator{
    int sum(int a,int b){
        return a+b;
    }
    float sum(float a,float b){
        return a+b;
    }
    double sum(int a,int b,int c){
        return a+b+c;
    }
}