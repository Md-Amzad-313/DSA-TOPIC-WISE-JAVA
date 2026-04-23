package linkedlist.basic;

public class pracrticelink {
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
            Node temp=new Node(data);
            if(head==null){
                head=temp;
            } else {
                tail.next=temp;
            }
            tail=temp;
        }
        void display(){
            Node temp=head;
            while (temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }
        void count(){
            Node temp=head;
            int size=0;
            while (temp!=null){
                size++;
                temp=temp.next;
            }
            System.out.println(size);
        }
        void insertAtFirst(int data){
            Node temp=new Node(data);
            if(tail==null){
                tail=temp;
            }
            else {
                temp.next=head;
            }
            head=temp;
        }
    }
    public static void main(String[] args) {
        linkedlist ll=new linkedlist();
//        ll.insertAtEnd(5);
//        ll.insertAtEnd(2);
//        ll.insertAtEnd(44);
//        ll.insertAtEnd(57);
//        ll.display();
//        ll.count();
        ll.insertAtFirst(8);
        System.out.println();
        ll.display();

    }
}
