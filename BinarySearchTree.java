// Store values in a tree ordered by their keys.
public class BinarySearchTree {
    private static class Node {
        int key;
        Node left, right;
        Node(int k) {
            key = k;
        }
    }

    private Node root;
    public void insert(int k) {
        if (root == null) {
            root = new Node(k);
            return;
        }
        Node n = root;
        while (true) {
            if (k == n.key) {
                return;
            }
            if (k < n.key) {
                if (n.left == null) {
                    n.left = new Node(k);
                    return;
                }
                n = n.left;
            } else {
                if (n.right == null) {
                    n.right = new Node(k);
                    return;
                }
                n = n.right;
            }
        }
    }

    public boolean contains(int k) {
        Node n = root;
        while (n != null) {
            if (k == n.key) {
                return true;
            }
            n = k<n.key ? n.left: n.right;
        }
        return false;
    }
}
