

class BSTNode {
    int data;
    BSTNode left;
    BSTNode right;

    BSTNode(int data) {
        this.data = data;
    }
}

class BinarySearchTree {
    BSTNode root;

    public void insert(int data) {
        root = insertRec(root, data);
    }

    private BSTNode insertRec(BSTNode root, int data) {
        if (root == null) {
            root = new BSTNode(data);
            return root;
        }
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(BSTNode root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }

    public boolean search(int data) {
        return searchRec(root, data);
    }

    private boolean searchRec(BSTNode root, int data) {
        if (root == null) return false;
        if (root.data == data) return true;
        if (data < root.data) return searchRec(root.left, data);
        return searchRec(root.right, data);
    }

    public int countLeaves() {
        return countLeavesRec(root);
    }

    private int countLeavesRec(BSTNode root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 1;
        return countLeavesRec(root.left) + countLeavesRec(root.right);
    }

    public int height() {
        return heightRec(root);
    }

    private int heightRec(BSTNode root) {
        if (root == null) return -1;
        int leftH = heightRec(root.left);
        int rightH = heightRec(root.right);
        return (leftH > rightH ? leftH : rightH) + 1;
    }

    public boolean isValidBST() {
        return isValidBSTRec(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isValidBSTRec(BSTNode root, int min, int max) {
        if (root == null) return true;
        if (root.data <= min || root.data >= max) return false;
        return isValidBSTRec(root.left, min, root.data) && isValidBSTRec(root.right, root.data, max);
    }

    public int min() {
        if (root == null) return -1;
        BSTNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    public int max() {
        if (root == null) return -1;
        BSTNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    public void delete(int data) {
        root = deleteRec(root, data);
    }

    private BSTNode deleteRec(BSTNode root, int data) {
        if (root == null) return root;
        if (data < root.data) {
            root.left = deleteRec(root.left, data);
        } else if (data > root.data) {
            root.right = deleteRec(root.right, data);
        } else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            root.data = minValue(root.right);
            root.right = deleteRec(root.right, root.data);
        }
        return root;
    }

    private int minValue(BSTNode root) {
        int min = root.data;
        while (root.left != null) {
            min = root.left.data;
            root = root.left;
        }
        return min;
    }
}

public class BSTAllMethods {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        int[] values = {5, 1, 3, 4, 2};
        for (int val : values) {
            bst.insert(val);
        }

        System.out.print("Inorder: ");
        bst.inorder();

        System.out.println("Search 3: " + bst.search(3));

        System.out.println("Leaf count: " + bst.countLeaves());

        System.out.println("Height: " + bst.height());

        System.out.println("Valid BST: " + bst.isValidBST());

        System.out.println("Min: " + bst.min());
        System.out.println("Max: " + bst.max());

        bst.delete(3);
        System.out.print("Inorder after delete 3: ");
        bst.inorder();
    }
}