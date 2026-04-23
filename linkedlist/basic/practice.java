package linkedlist.basic;

public class practice {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }

    public static void display(Node head){
        while (head!=null){
            System.out.print(head.data+" ");
            head=head.next;
        }
        System.out.println();
    }

    public static int length(Node head){
        int count=0;
        while(head!=null){
            count++;
            head=head.next;
        }
        return count;
    }

    public static int lengthrec(Node head){
        if(head==null) return 0;
        else return 1+lengthrec(head.next);
    }

    public static int add(Node head){
        int sum=0;
        while (head!=null){
            sum+= head.data;
            head=head.next;
        }
        return sum;
    }

    public static void displayrec(Node head){
        if(head==null) return;
        System.out.print(head.data+" ");
        displayrec(head.next);
    }

    public static void displayrev(Node head){
        if(head==null) return;
        displayrev(head.next);
        System.out.print(head.data+" ");
    }

    public static void disploop(Node head){
        for(int i=0;i<5;i++){
            System.out.print(head.data+" ");
            head=head.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a=new Node(1);
        Node b=new Node(2);
        Node c=new Node(3);
        Node d=new Node(4);
        Node e=new Node(5);

        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        System.out.print("the element of linked list is: ");
        display(a);
        System.out.print("display through for loop is: ");
        disploop(a);
        int ln=length(a);
        System.out.println("length of linked list is :"+ ln);
        int len=lengthrec(a);
        System.out.println("the lenth by rec is: "+len);
        int total=add(a);
        System.out.println("the sum of all element of ll is: "+total);
        System.out.print("display throgh rec is: ");
        displayrec(a);
        System.out.println();
        System.out.print("inverse of linked list is: ");
        displayrev(a);
    }


}
