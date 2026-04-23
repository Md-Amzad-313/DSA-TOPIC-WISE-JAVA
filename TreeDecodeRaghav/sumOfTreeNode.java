//package TreeDecodeRaghav;
//
// class Node{
//    int val;
//    Node left;
//    Node right;
//    Node(int val){
//        this.val=val;
//    }
//}
//public class sumOfTreeNode {
//    public static void main(String[] args) {
//        Node a = new Node(1);
//        Node b = new Node(2);
//        Node c = new Node(3);
//        Node d = new Node(4);
//        Node e = new Node(5);
//        Node f = new Node(6);
//        Node g = new Node(7);
//        a.left = b;
//        a.right = c;
//        b.left = d;
//        b.right = e;
//        c.left = f;
//        c.right = g;
//        System.out.println(displaySum(a));
//    }
//
//    private static int displaySum(Node root) {
//        if (root == null) return 0;
//        int sum = root.val + displaySum(root.left) + displaySum(root.right);
//        return sum;
//    }
//}