package stack;

public class practice {

    public static class Stack{
        int[] arr=new int[5];
        int idx=0;

        void push(int x){
            arr[idx]=x;
            idx++;
        }

        void display(){
            for (int i=0;i<idx;i++){
                System.out.print(arr[i]+" ");
            }
        }
        int pop(){
            if(idx==0){
                return -1;
            }
            else{
                int top=arr[idx-1];
                arr[idx-1]=0;
                idx--;
                return top;
            }
        }
        int peek(){
            if(idx==0) return -1;
            return arr[idx-1];
        }
        int size(){
            return arr.length;
        }

        boolean isEmpty(){
            if(idx==0) return true;
            else return false;
        }
        boolean isFull(){
            if(idx==arr.length) return true;
            else return false;
        }

    }
    public static void main(String[] args) {
        Stack st=new Stack();
        st.push(4);
        st.push(56);
        st.push(3);
        st.display();
        System.out.println(st.isEmpty());


    }
}
