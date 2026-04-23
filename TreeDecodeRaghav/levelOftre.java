package TreeDecodeRaghav;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val=val;
    }
}

public class levelOftre {
    public static void main(String[] args) {
        Node a=new Node(1);
        Node b=new Node(2);
        Node c=new Node(0);
        Node d=new Node(4);
        Node e=new Node(5);
        Node f=new Node(10);
        Node g=new Node(7);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        c.left=f;
        c.right=g;
        System.out.println(findLevel(a));

    }
    public static int findLevel(Node root){
        if(root==null) return 0;
        int a=findLevel(root.left);
        int b=findLevel(root.right);

        int level=1+Math.max(a,b);
        return level;
    }
}
//yaad rhe size =level-1 hota hai;


