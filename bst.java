public class bst {
    public class Node {
        private int value;
        private Node left;
        private Node right;

        public Node(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    private Node root;

    public bst() {
        root = null;
    }

    private int height(Node node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public void insert(int value) {
        root = insert(value, root);
    }

    private Node insert(int value, Node node) {
        if (node == null) {
            return new Node(value);
        }

        if (value < node.value) {
            node.left = insert(value, node.left);
        } else if (value > node.value) {
            node.right = insert(value, node.right);
        }

        return node;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void display() {
        display(this.root, "root node: ");
    }

    private void display(Node node, String details) {
        if (node == null) {
            return;
        }

        System.out.println(details + node.value);
        display(node.left, "left child of " + node.value + ": ");
        display(node.right, "right child of " + node.value + ": ");
    }

    public boolean balanced() {
        return balanced(root);
    }

    private boolean balanced(Node node) {
        if (node == null) {
            return true;
        }
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        return Math.abs(leftHeight - rightHeight) <= 1 && balanced(node.left) && balanced(node.right);
    }
    public void populate(int[] nums) {
        for (int num : nums) {
            this.insert(num);
        }
    }
    
    public void populatesorted(int[] nums){
        populatesorted(nums,0,nums.length);
    }
    
    private void populatesorted(int[] nums,int start,int end){
        if(start >= end){
            return;
        }
        int mid = (start + end) / 2;
        this.insert(nums[mid]);
        populatesorted(nums, start,mid);
        populatesorted(nums,mid+1 ,end);
    }
    public void preorder(){
        preorder(root);
        System.out.println();
    }
    private void preorder(Node node){
        if(node == null){
            return;
        }
        
        System.out.print(node.value+" ");
        preorder(node.left);
        preorder(node.right);
    }
   
    public void inorder(){
        inorder(root);
        System.out.println();
    }
    private void inorder(Node node){
        if(node == null){
            return;
        }
        
        inorder(node.left);
        System.out.print(node.value+" ");
        inorder(node.right);
    }
    
    public void postorder(){
        postorder(root);
        System.out.println();
    }
    private void postorder(Node node){
        if(node == null){
            return;
        }
       
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.value+" ");
    }
    
    

    public static void main(String[] args) {
        bst tree = new bst();
        int [] nums = {40,30,25,35,50,45,60};
        tree.populate(nums);

        tree.display();
        tree.preorder();
        tree.inorder();
        tree.postorder();
        System.out.println("Successfully completed the binary search tree...");
    }
}
