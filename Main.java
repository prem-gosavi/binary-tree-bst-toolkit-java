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

        System.out.println("Height : " + tree.height(tree.root));

        System.out.println(("Count Leaf Node : " + tree.countLeafNoded(tree.root)));

        System.out.println("Count Internal Nodes : " + tree.countInternalNodes(tree.root));

        System.out.println("Max Value : " + tree.maxValue(tree.root));

        System.out.println("Min value : " + tree.minValue(tree.root));

        System.out.println("Search 6 : " + tree.search(tree.root, 6));

        System.out.println("Search 10 : " + tree.search(tree.root, 10));

        System.out.print("Level Order : ");
        tree.levelOrder(tree.root);

        System.out.println();

        System.out.println("Diameter : " + tree.diameter(tree.root).diameter);

    }
}
