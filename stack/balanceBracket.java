//package stack;
//
//    // question   find the given bracket string is balanced or not?
//   //Hints (Algorithm)
//    /* step 1  we have to input a string of bracket
//       step 2  we create a function and pass the string to that function.
//       step 3  we create a stack of character in that function.
//       step 4  we iterate in string and retrieve the char at indeces.
//       step 5  we compare the character in three parts:
//                          1, if char==( than push in stack.
//                          2, else ,if stack is empty than return false.
//                                   other wise pop the top most character of stack.
//      step 6 now simply check the size of stack and gets result.
//     */
//import java.util.Scanner; Stack<Character> st=new Stack<>();
//        int n=str.length();
//        for(int i=0;i<n;i++){
//        char ch=str.charAt(i);
//        if(ch=='('){
//        st.push('(');
//        }
//        else{
//        if(st.size()==0) return false;
//        if(st.peek()=='('){
//        st.pop();
//        }
//        }
//        }
//        if(st.size()==0){
//        return true;
//        }
//        else return false;
//import java.util.Stack;
//
//public class balanceBracket {
//
//    public static boolean isBalanced(String str){
//
//    }
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.print("enter your bracket string: ");
//        String str=sc.nextLine();
//        System.out.println(isBalanced(str));
//    }
//}
