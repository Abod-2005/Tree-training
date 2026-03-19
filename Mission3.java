import java.util.*;

public class Mission3 {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
            left =null;
            right = null;
        }
    }

    // إضافة عنصر للشجرة (BST)
    private static Node add(Node current, int data){
        if (current == null)
            return new Node(data);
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

    // حساب مجموع القيم داخل المجال [L, R]
    public static int rangeSum(Node root, int L, int R) {
        if (root == null)
            return 0;

        if (root.data < L)
            return rangeSum(root.right, L, R);
        else if
        (root.data > R) return rangeSum(root.left, L, R);
        else
            return root.data + rangeSum(root.left, L, R) + rangeSum(root.right, L, R);
    }



    public static void main(String[] args) {

        int[] arr = {10, 5, 15, 3, 7, 18};

        // بناء BST
        Node root = buildBST(arr);

        int L = 15;
        int R = 18;

        // حساب مجموع القيم داخل المجال
        int result = rangeSum(root, L, R);

        System.out.println("Range Sum = " + result);
    }

}
