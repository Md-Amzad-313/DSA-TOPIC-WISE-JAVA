package linkedlist.basic;

public class insertend {

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static class linkedlist{
        Node head=null;
        Node tail=null;
        void insertAtEnd(int data){
            Node temp=new Node(data);           //CREATE A NEW NODE WITH GIVEN DATA
            if(head==null){
                head=temp;                    //TEMP KO UTHAKAR HEAD ME RAKH DIYA
            }
            else{
                tail.next=temp;              //NHI TO TAIL KO NEXT SE CONNECT KAR DO
            }
            tail=temp;               // TAIL KO UTHAKAR TEMP PE RAKH DIYA
        }
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }
        int size(){
            Node temp=head;
            int count=0;
            while(temp!=null){
                count++;
                temp=temp.next;
            }
            return count;
        }

    }
    public static void main(String[] args) {
        linkedlist ll=new linkedlist();
        ll.insertAtEnd(4);
        ll.insertAtEnd(5);
        ll.insertAtEnd(20);
        ll.display();
        ll.insertAtEnd(45);
        System.out.println();
        ll.display();
        System.out.println(ll.size());
    }
}
