public class Main {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.createSampleTree();
        
        System.out.println("Tree Created Successfully");

        System.out.println("preorder : ");
        tree.preorder(tree.root);

        System.out.println();

        System.out.println("inorder : ");
        tree.inorder(tree.root);

        System.out.println();

        System.out.println("postorder : ");
        tree.postorder(tree.root);

        System.out.println();

        System.out.println("Total Nodes : " + tree.countNode(tree.root));

        System.out.println("Sum of Nodes : " + tree.sumNodes(tree.root));
    }
}
