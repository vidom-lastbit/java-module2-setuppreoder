public class PreOrderTraversal {

    Node root;

    PreOrderTraversal() {
        root = null;
    }

    void preOrder(Node node) {
        if (node == null) {
            return;
        }

        System.out.print(node.key + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    public static void main(String[] args) {
        PreOrderTraversal tree = new PreOrderTraversal();

        tree.root = new Node(27);
        tree.root.left = new Node(14);
        tree.root.right = new Node(35);
        tree.root.left.left = new Node(10);
        tree.root.left.right = new Node(19);
        tree.root.right.left = new Node(31);
        tree.root.right.right = new Node(42);

        System.out.println("Pre-order result (Root -> Left -> Right):");
        tree.preOrder(tree.root);
    }
}