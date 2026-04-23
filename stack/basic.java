package stack;
import java.util.Scanner;
import java.util.Stack;
public class basic {

//            public static void displayreverseRec(Stack<Integer> st) {
//                if (st.size() == 0){
//                    return;
//                }
//                int top=st.pop();
//                System.out.print(top+" ");
//                displayreverseRec(st);
//                st.push(top);
//
//            }
//
//    public static void displayRec(Stack<Integer> st) {
//        if (st.size() == 0){
//            return;
//        }
//        int top=st.pop();
//        displayRec(st);
//        System.out.print(top+" ");
//        st.push(top);
//
//    }


    public static void main(String[] args) {

//        Stack<Integer> st = new Stack<>();
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter size of st: ");
//        int n = sc.nextInt();
//        for (int i = 0; i < n; i++) {
//            int x = sc.nextInt();
//            st.push(x);
//        }

//        Stack<Integer> st=new Stack();
//        System.out.println("size is  "+st.size());
//        System.out.println( "stack is eppty  "+st);
//        st.push(3);
//        st.push(32);
//        st.push(34);
//        st.push(37);
////        System.out.println(st);
////        System.out.println(st.size());
////        st.pop();
////        System.out.println(st);
////        System.out.println(st.peek());
//        while (st.size()>2){     //for accessing second element is
//            st.pop();
//        }
//        System.out.println( "second element is :"+st.peek());


        //copy one element of stack in another stack
//        Stack<Integer> st=new Stack();
//        Stack<Integer> pt=new Stack();
//        st.push(1);
//        st.push(2);
//        st.push(3);
//        st.push(4);
//        st.push(5);
//        System.out.println("element of first stack is :"+st);
//        System.out.println("peek is :"+st.peek());
//        while(pt.size()<st.size()){
//            pt.push(st.peek());
//        }
//        System.out.println("element of second stsck is "+st);
//        System.out.println("peek is: "+pt.peek());

        //taking input element of stack;

//        Stack<Integer> st=new Stack();
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter the size of the stsck: ");
//        int n=sc.nextInt();
//        System.out.println("enter elements of stack: ");
//        for (int i=0;i<n;i++){
//            int x=sc.nextInt();
//            st.push(x);
//        }
//        System.out.println(st);


        //COPY IN REVERSE ORDER;
//
       Stack<Integer> st=new Stack<>();
       Stack<Integer> pt=new Stack<>();
       Scanner sc=new Scanner(System.in);
        System.out.println("enter size of first stack:");
        int n=sc.nextInt();
        System.out.println("enter element of Stack:");
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            st.push(x);
        }
        System.out.println("element of stack st is:"+st);
        while(st.size()>0){
            pt.push(st.pop());
        }
//        System.out.println("element of stack pt is: "+pt);

        Stack<Integer> rt=new Stack<>();
        while(pt.size()>0){
            rt.push(pt.pop());
        }
//        System.out.println("element of rt is: "+rt);

        while(rt.size()>0){
            st.push(rt.pop());
        }
        System.out.println("reverse of st is: "+st);


        //PUSH AT BOTTOM:-

//
//        Stack<Integer> st=new Stack<>();
//        Stack<Integer> pt=new Stack<>();
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter size of st: ");
//        int n=sc.nextInt();
//        for(int i=0;i<n;i++){
//            int x=sc.nextInt();
//            st.push(x);
//
//        }
//        System.out.println("elemrnt of st is: "+st);
//        while(st.size()>0){
//            pt.push(st.pop());
//        }
//        System.out.println("enter element to be push: ");
//        int a=sc.nextInt();
//        st.push(a);
//        while(!pt.isEmpty()){
//            st.push(pt.pop());
//        }
//        System.out.println("element of new stsck is :"+st);


        //PUSH ELEMENT AT ANY INDEX:-


//        Stack<Integer> st=new Stack<>();
//        Stack<Integer> pt=new Stack<>();
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter size of st: ");
//        int n=sc.nextInt();
//        for(int i=0;i<n;i++){
//            int x=sc.nextInt();
//            st.push(x);
//
//        }
//        System.out.println("elemrnt of st is: "+st);
//        while(st.size()>2){
//            pt.push(st.pop());
//        }
//        System.out.println("enter element to be push: ");
//        int a=sc.nextInt();
//        st.push(a);
//        while(!pt.isEmpty()){
//            st.push(pt.pop());
//        }
//        System.out.println("element of new stsck is :"+st);


        //DISPLAY RECURSIVELY:-

//        System.out.println(st);
//        displayreverseRec(st);
//        System.out.println();
//        System.out.println(st);
//        displayRec(st);

        // REMOVE BOTTOM ELEMENT:-

//        Stack<Integer> mt=new Stack<>();
//        System.out.println("original stack is: "+st);
//        while(st.size()>1){
//            mt.push(st.pop());
//        }
//        st.pop();
//        while(mt.size()>0){
//            st.push(mt.pop());
//        }
//        System.out.println("element of st is: "+st);


        //REMOVE AT ANY INDEX:-

//        Stack<Integer> mt = new Stack<>();
//        System.out.println("original stack is: " + st);
//        while (st.size() > 4) {
//            mt.push(st.pop());
//        }
//        st.pop();
//        while (mt.size() > 0) {
//            st.push(mt.pop());
//        }
//        System.out.println("element of st is: " + st);


    }
}
