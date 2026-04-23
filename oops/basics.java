

    class sample
    {
        int a=5,b=60;
        sample(int a,int b){
           a=a;
            b=b;
            System.out.println("local value is:"+a);
            System.out.println("instance value is:"+this.a);
            System.out.println(b);
        }
    }
    class A{

    public static void main(String[] args)
    {
            sample obj1=new sample(40,20);
    }
}
