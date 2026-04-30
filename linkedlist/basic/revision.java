package linkedlist.basic;

public class revision {
    public static class Node{
        Node next;
        int data;
        Node(int data){
            this.data=data;
        }
    }
    public static class linkedlist{
        Node head=null;
        Node tail=null;

        void insertATEnd(int data){
            Node temp=new Node(data);
            if(head==null){
                head=temp;
            }
            else {
                tail.next=temp;
            }
            tail=temp;

        }
        void insertAtFirst(int data){
            Node temp=new Node(data);
            if(head==null){
                head=temp;
            }
            else {
                temp.next=head;
            }
            head=temp;

        }
        void display(){
            Node temp=head;
            while (temp!=null){
                System.out.print(temp.data+ " ");
                temp=temp.next;
            }
        }
        int count(){
            int total=0;
            Node temp=head;
            while(temp!=null){
                total++;
                temp=temp.next;
            }
            return total;
        }
        int sum(){
            int total=0;
            Node temp=head;
            while(temp!=null){
                total+= temp.data;
                temp=temp.next;
            }
            return total;
        }
    }
    public static void main(String[] args) {
        linkedlist ll=new linkedlist();
        ll.insertATEnd(50);
        ll.insertATEnd(40);
        ll.insertATEnd(30);
        ll.insertATEnd(20);
        ll.insertATEnd(10);
        ll.display();
        System.out.println();
        ll.insertAtFirst(4);
        ll.display();
        System.out.println();
        System.out.println(ll.count());
        System.out.println(ll.sum());

    }
}
