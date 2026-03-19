import java.util.*;

public class Mission5 {
    static int preIndex = 0;

    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }

    // بناء الشجرة
    public static Node buildTree(int[] preorder, int[] inorder, int start, int end) {
        if (start > end)
            return null;

        //  الجذر من preorder
        Node root = new Node(preorder[preIndex++]);

        //  إذا عقدة واحدة فقط
        if (start == end)
            return root;

        //نبحث عن الجذر في inorder
        int inIndex = find(inorder, start, end, root.data);

        //  نبني اليسار واليمين
        root.left = buildTree(preorder, inorder, start, inIndex - 1);
        root.right = buildTree(preorder, inorder, inIndex + 1, end);

        return root;
    }

    // البحث عن قيمة في inorder
    static int find(int[] arr, int start, int end, int value) {
        for (int i = start; i <= end; i++) {
            if (arr[i] == value) return i;
        }
        return -1;
    }

    // طباعة Postorder
    public static void postOrder(Node root) {
        if (root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }




    public static void main(String[] args) {

        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder  = {9, 3, 15, 20, 7};

        preIndex = 0; // مهم جدًا قبل البناء

        Node root = buildTree(preorder, inorder, 0, inorder.length - 1);

        postOrder(root);
    }

}
