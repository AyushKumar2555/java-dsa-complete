public class AVLTree 
{
    // Node class
    class Node 
    {
        int key, height;
        Node left, right;

        Node(int d) 
        {
            key = d;
            height = 1;
        }
    }

    private Node root;

    // Get height
    public int height()
    {
    	return height(root);
    }
    private int height(Node node) 
    {
        if (node == null)
            return 0;
        return node.height;
    }

    // Get max
    private int max(int a, int b) 
    {
        return (a > b) ? a : b;
    }

    // Right rotate
    private Node rightRotate(Node y) 
    {
        Node x = y.left;
        Node T2 = x.right;

        // Rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // Left rotate
    private Node leftRotate(Node x) 
    {
        Node y = x.right;
        Node T2 = y.left;

        // Rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // Get balance factor
    private int getBalance(Node node) 
    {
        if (node == null)
            return 0;
        return height(node.left) - height(node.right);
    }

    
    // Insert node
    public void insert(int key)
    {
    	root = insert(root, key);
    }
    private Node insert(Node node, int key) 
    {

        // Normal BST insertion
        if (node == null)
            return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;

        // Update height
        node.height = max(height(node.left), height(node.right)) + 1;

        // Get balance factor
        int balance = getBalance(node);

        // LEFT LEFT CASE
        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        // RIGHT RIGHT CASE
        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        // LEFT RIGHT CASE
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RIGHT LEFT CASE
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Inorder traversal
    
    public void inorder()
    {
    	inorder(root);
    }
    
    private void inorder(Node node) 
    {
        if (node != null) 
        {
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }
    }

    // Main method
    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        tree.insert(10);
        tree.insert(20);
        tree.insert(30);
        tree.insert(40);
        tree.insert(50);
        tree.insert(25);

        System.out.println("Inorder Traversal:");
        tree.inorder();
    }
}