import java.util.*;

public class Mission1 {

    // تعريف العقدة
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;  // جذر الشجرة

    // الكونستركتر
    public Mission1() {
        this.root = null;
    }

    // بناء الشجرة من Level Order Array مع تجاهل -1
    public void buildTree(int[] arr) {
        if (arr.length == 0) return; // اذا المصفوفة فارغة نرجع

        int i = 0;

        // إيجاد أول عنصر صالح (ليس -1) ليكون الجذر
        while (i < arr.length && arr[i] == -1) i++;

        if (i == arr.length) return; // كل العناصر -1 → شجرة فارغة

        root = new Node(arr[i]);
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        i++; // نبدأ من العنصر بعد الجذر

        while (!queue.isEmpty() && i < arr.length) {
            Node current = queue.poll();

            // الابن الأيسر
            while (i < arr.length && arr[i] == -1) i++; // تخطي -1
            if (i < arr.length) {
                current.left = new Node(arr[i]);
                queue.add(current.left);
                i++;
            }

            // الابن الأيمن
            while (i < arr.length && arr[i] == -1) i++; // تخطي -1
            if (i < arr.length) {
                current.right = new Node(arr[i]);
                queue.add(current.right);
                i++;
            }
        }
    }

    // Level Order Traversal مع طباعة كل مستوى
    public void breadthTraverse() {
        if (root == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            System.out.print("Level " + level + ": ");

            for (int i = 0; i < size; i++) {
                Node current = queue.poll();
                System.out.print(current.data);

                if (i < size - 1) System.out.print(" ");

                if (current.left != null) {
                    queue.add(current.left);
                }
                if (current.right != null) {
                    queue.add(current.right);
                }
            }

            System.out.println();
            level++;
        }
    }

    public static void main(String[] args) {
        // إنشاء كائن
        Mission1 tree = new Mission1();

        int[] arr = {7,4,-1,8,7,5, 4};

        // بناء الشجرة
        tree.buildTree(arr);
        // طباعة الشجرة مستوى مستوى
        tree.breadthTraverse();
    }
}

