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
//public class prodOfNonZero {
//    public static void main(String[] args) {
//        Node a=new Node(1);
//        Node b=new Node(2);
//        Node c=new Node(0);
//        Node d=new Node(4);
//        Node e=new Node(5);
//        Node f=new Node(0);
//        Node g=new Node(7);
//        a.left=b;
//        a.right=c;
//        b.left=d;
//        b.right=e;
//        c.left=f;
//        c.right=g;
//        System.out.println(dispProd(a));
//
//    }
//    public static int dispProd(Node root){
//        if (root == null) return 1;
//
//        int left = dispProd(root.left);
//        int right = dispProd(root.right);
//
//        if (root.val == 0) {
//            return left * right;  // children ka product return karo
//        }
//
//        return root.val * left * right;
//    }
//}
