//package TreeDecodeRaghav;
//class Node{
//    int val;
//    Node left;
//    Node right;
//    Node(int val){
//        this.val=val;
//    }
//}
//
//public class MaxValNode {
//    public static void main(String[] args) {
//        Node a=new Node(1);
//        Node b=new Node(2);
//        Node c=new Node(0);
//        Node d=new Node(4);
//        Node e=new Node(5);
//        Node f=new Node(10);
//        Node g=new Node(7);
//        a.left=b;
//        a.right=c;
//        b.left=d;
//        b.right=e;
//        c.left=f;
//        c.right=g;
//        System.out.println(maxNode(a));
//
//    }
//    public static int maxNode(Node root){
//        if(root==null) return Integer.MIN_VALUE;
//        int max=Math.max(root.val,Math.max(maxNode(root.left),maxNode(root.right)));
//        return max;
//    }
//}
