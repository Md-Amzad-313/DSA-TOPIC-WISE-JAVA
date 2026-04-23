package linkedlist.basic;

public class newPractice {

    public static void display(Node head){
        while(head!=null){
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

    public static int sum(Node head){
        int add=0;
        while(head!=null){
            add=add+head.data;
            head=head.next;
        }
        return add;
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
    public static void displaybyloop(Node head){
        for(int i=0;i<5;i++){
            System.out.print(head.data+" ");
            head=head.next;
        }
    }
    public static int getcount(Node head){
        if(head==null) return 0;
        else{
            return 1+getcount(head.next);
        }
    }

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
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
//        System.out.print("element of linked list is: ");
//        display(a);
//        System.out.print("length of the linked list is: ");
//        System.out.println(length(a));
//        System.out.println("sum of all element of list is: "+sum(a));
//        System.out.print("display throgh rec is: ");
//        displayrec(a);
//        System.out.print("reverse of list is: ");
//        displayrev(a);
//        System.out.print("display by for loop is: ");
//        displaybyloop(a);
        int len=getcount(a);
        System.out.print("length by recursively is: "+len);

    }
}
