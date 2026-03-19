import java.util.*;

public class Mission4 {
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    // إضافة عنصر للشجرة (BST)
    private static Mission4.Node add(Mission4.Node current, int data){
        if (current == null)
            return new Mission4.Node(data);
        if (data < current.data)
            current.left = add(current.left, data);
        else
            current.right = add(current.right, data);
        return current;
    }

    // بناء BST من مصفوفة
    public static Node buildBST(int[] arr) {
        Node root = null;
        for (int val : arr) {
            root = add(root, val);
        }
        return root;
    }

    // إيجاد LCA
    public static Node lowestCommonAncestor(Node root, int p, int q) {
        while (root != null) {
            if (p < root.data && q < root.data) {              //معرفة إذا كان كلا العقدتين p و q أصغر من العقدة الحالية
                root = root.left;
            } else if (p > root.data && q > root.data) {         // معرفة إذا كان كلا العقدتين p و q أكبر من العقدة الحالية
                root = root.right;
            } else {
                return root; // وجدنا الـ LCA
            }
        }
        return null;
    }

    // تجربة
    public static void main(String[] args) {
        int[] arr = {6, 2, 8, 0, 4, 7, 9};
        Node root = buildBST(arr);

        int p = 2, q = 8;
        Node lca = lowestCommonAncestor(root, p, q);
        System.out.println(lca.data);
    }
}
