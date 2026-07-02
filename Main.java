import java.util.Scanner;

import javax.naming.ldap.SortKey;

public class Main {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        Scanner sc = new Scanner(System.in);

        // Default BST
        tree.root = tree.insert(tree.root, 8);
        tree.root = tree.insert(tree.root, 5);
        tree.root = tree.insert(tree.root, 3);
        tree.root = tree.insert(tree.root, 6);
        tree.root = tree.insert(tree.root, 10);
        tree.root = tree.insert(tree.root, 11);
        tree.root = tree.insert(tree.root, 14);

        while (true) {

            System.out.println("\n================================");
            System.out.println(" Binary Tree & BST Toolkit");
            System.out.println("================================");
            System.out.println("1. Display BST");
            System.out.println("2. Insert Node");
            System.out.println("3. Delete Node");
            System.out.println("4. Search Node");
            System.out.println("5. Find Minimum");
            System.out.println("6. Find Maximum");
            System.out.println("7. Display Statistics");
            System.out.println("8. Exit");

            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nBST : ");
                    tree.inorder(tree.root);
                    System.out.println();
                    break;

                case 2:
                    System.out.println("Enter Value : ");
                    int value = sc.nextInt();
                    tree.root = tree.insert(tree.root, value);
                    System.out.println("✅ Node Inserted Successfully.");
                    break;

                case 3:
                    System.out.println("Enter Value : ");
                    int deleteValue = sc.nextInt();
                    tree.root = tree.delete(tree.root, deleteValue);
                    System.out.println("✅ Node Deleted Successfully.");
                    break;

                case 4:
                    System.out.println("Enter Value : ");
                    int searchValue = sc.nextInt();

                    if(tree.searchBST(tree.root, searchValue)){
                        System.out.println("✅ Node Found.");
                    }else{
                        System.out.println("❌ Node Not Found");
                    }
                    break;

                case 5:
                    System.out.println("Minimum Value : " + tree.findMin(tree.root).data);
                    break;

                case 6:
                    System.out.println("Maximum Value : " + tree.findMax(tree.root).data);
                    break;

                case 7:
                    System.out.println("\n========== TREE STATISTICS ==========");
                    System.out.println("Total Nodes : " + tree.countNode(tree.root));
                    System.out.println("Sum of Nodes : " + tree.sumNodes(tree.root));
                    System.out.println("Height : " + tree.height(tree.root));
                    System.out.println("Minimum : " + tree.findMin(tree.root).data);
                    System.out.println("Maximum : " + tree.findMax(tree.root).data);
                    break;

                case 8:
                    System.out.println("Thank you....");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice.");
                    break;
            }
        }
        // tree.createSampleTree();
        
        // System.out.println("Tree Created Successfully");

        // System.out.println("preorder : ");
        // tree.preorder(tree.root);

        // System.out.println();

        // System.out.println("inorder : ");
        // tree.inorder(tree.root);

        // System.out.println();

        // System.out.println("postorder : ");
        // tree.postorder(tree.root);

        // System.out.println();

        // System.out.println("Total Nodes : " + tree.countNode(tree.root));

        // System.out.println("Sum of Nodes : " + tree.sumNodes(tree.root));

        // System.out.println("Height : " + tree.height(tree.root));

        // System.out.println(("Count Leaf Node : " + tree.countLeafNoded(tree.root)));

        // System.out.println("Count Internal Nodes : " + tree.countInternalNodes(tree.root));

        // System.out.println("Max Value : " + tree.maxValue(tree.root));

        // System.out.println("Min value : " + tree.minValue(tree.root));

        // System.out.println("Search 6 : " + tree.search(tree.root, 6));

        // System.out.println("Search 10 : " + tree.search(tree.root, 10));

        // System.out.print("Level Order : ");
        // tree.levelOrder(tree.root);

        // System.out.println();

        // System.out.println("Diameter : " + tree.diameter(tree.root).diameter);

        // tree.root = tree.insert(tree.root, 8);
        // tree.root = tree.insert(tree.root, 5);
        // tree.root = tree.insert(tree.root, 3);
        // tree.root = tree.insert(tree.root, 6);
        // tree.root = tree.insert(tree.root, 10);
        // tree.root = tree.insert(tree.root, 11);
        // tree.root = tree.insert(tree.root, 14);
         
        // System.out.println("Inorder Traversal : ");
        // tree.inorder(tree.root);

        // System.out.print("\nSearch 6 : " + tree.searchBST(tree.root, 6));
        // System.out.print("\nSearch 14 : " + tree.searchBST(tree.root, 14));
        // System.out.print("\nSearch 100 : " + tree.searchBST(tree.root, 100));
        // System.out.println();

        // System.out.println("Minimum : " + tree.findMin(tree.root).data);
        // System.out.println("Maximum : " + tree.findMax(tree.root).data);

        // System.out.println("Befor Delete : ");
        // tree.inorder(tree.root);

        // tree.root = tree.delete(tree.root, 10);

        // System.out.println();

        // System.out.println("After Delete : ");
        // tree.inorder(tree.root);
    }
}
