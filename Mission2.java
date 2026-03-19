import java.util.*;

public class Mission2 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;
    private Integer prev = null;  // لتتبع آخر قيمة

    // التحقق باستخدام Inorder
    private boolean isBSTInorder(Node node) {
        if (node == null) return true;

        // تحقق من اليسار
        if (!isBSTInorder(node.left)) return false;

        // تحقق من الترتيب
        if (prev != null && node.data <= prev) {
            return false;
        }

        prev = node.data;  // تحديث القيمة السابقة

        // تحقق من اليمين
        return isBSTInorder(node.right);
    }

    public boolean checkBST() {
        prev = null; // إعادة التهيئة
        return isBSTInorder(root);
    }
    public static void main(String[] args) {

        Mission2 tree = new Mission2();

        // نبني شجرة BST يدويًا
        tree.root = new Node(10);
        tree.root.left = new Node(5);
        tree.root.right = new Node(15);
        tree.root.left.left = new Node(8);
        tree.root.left.right = new Node(7);

        // نتحقق هل هي BST
        System.out.println(tree.checkBST());
    }

}
