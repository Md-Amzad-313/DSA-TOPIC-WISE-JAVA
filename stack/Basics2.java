package stack;

import java.util.Scanner;
import java.util.Stack;

public class Basics2 {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        Scanner sc =new Scanner(System.in);
        System.out.println("enter Size of the Stack :");
        int n = sc.nextInt();
        System.out.println("enter "+ n+ "element of stack :");
        for (int i=0;i<n;i++){
            int x=sc.nextInt();
            st.push(x);
        }
        System.out.println("original stck is :"+ st);


        //COPY ONE ELEMENT OF STACK IN ANOTHER

//        Stack<Integer> pt = new Stack<>();
//        while(st.size()!=0){
//            pt.push(st.pop());
//        }
////        System.out.println("new stack is :"+pt);
//        Stack<Integer> rt=new Stack<>();
//        while(pt.size()!=0){
//            rt.push(pt.pop());
//        }
//        while (rt.size()!=0){
//            st.push(rt.pop());
//        }
//        System.out.println("After Reverse the stack is :"+st);

        Stack<Integer> pt =new Stack<>();
        while (st.size()!=0){
            pt.push(st.pop());
        }
        System.out.print("enter element to be push :");
        int x=sc.nextInt();
    }
}
