package stack;


public class llimplementation {

    public static class Node{            //user define data type
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }
    public static class LLStack{            //user define data structure
        private Node head=null;
        private int size=0;

        void push(int x){
            Node temp=new Node(x);           //creating new node temp of the given value
            temp.next=head;                  //temp ke next par head ko daal diya
            head=temp;                       //head ko uthakar temp pe daal diya
            size++;
        }
        int pop(){
            if(head==null){
                System.out.println("satck is empty");
                return -1;
            }
            int x= head.val;                //x ke ander pehle head ki value ko extract kar liya
            head=head.next;                 //head ko uthakar next pe rakh diya
            size--;
            return x;                        //pop se woh particular value bhi milti hai
        }
        int peek(){
            if(head==null){
                System.out.println("satck is empty!");
                return -1;
            }
            return head.val;                 //easily head ki value ko return karega
        }
        void displayrec(Node h){
            if(h==null) return;
            displayrec(h.next);
            System.out.print(h.val+" ");

        }
        void display(){
            displayrec(head);
            System.out.println();            //for giving new line
        }
        void displayrev(){                   //for print reverse of stack
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp=temp.next;
            }
            System.out.println();
        }
        int size(){
            return size;
        }
        boolean isEmpty(){
            if(size==0) return true;
            return false;
        }

    }

    public static void main(String[] args) {
        LLStack st = new LLStack();
        st.push(4);
        st.display();        //4
        st.push(5);
        st.display();        //4 5
        st.push(1);
        st.display();        //4 5 1
        System.out.println(st.size());            //3
        st.pop();
        st.display();        //4 5
        System.out.println(st.size());          //2
        st.push(7);
        st.display();        //4 5 7
        st.displayrev();
    }
}
