/*
 * Binary Tree & BST Toolkit
 *
 * Author : Prem Gosavi
 *
 * Menu Driven Console Application
 */
package src;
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

        System.out.println("\n=================================================");
        System.out.println("        Binary Tree & BST Toolkit (Java)");
        System.out.println("=================================================");
        System.out.println("[1] Display BST");
        System.out.println("[2] Insert Node");
        System.out.println("[3] Delete Node");
        System.out.println("[4] Search Node");
        System.out.println("[5] Find Minimum");
        System.out.println("[6] Find Maximum");
        System.out.println("[7] Tree Statistics");
        System.out.println("[8] Exit");
        System.out.println("=================================================");


        System.out.print("Enter Your Choice : ");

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
                    System.out.println("\n======================================");
                    System.out.println(" Node Inserted Successfully.");
                    System.out.println("======================================");
                    break;

                case 3:
                    System.out.println("Enter Value : ");
                    int deleteValue = sc.nextInt();
                    tree.root = tree.delete(tree.root, deleteValue);
                    System.out.println("\n======================================");
                    System.out.println(" Node Deleted Successfully.");
                    System.out.println("======================================");
                    break;

                case 4:
                    System.out.println("Enter Value : ");
                    int searchValue = sc.nextInt();

                    if(tree.searchBST(tree.root, searchValue)){
                        System.out.println("\n======================================");
                        System.out.println(" Node Found.");
                        System.out.println("======================================");
                    }else{
                        System.out.println("\n======================================");
                        System.out.println(" Node Not Found.");
                        System.out.println("======================================");
                    }
                    break;

                case 5:
                    System.out.println("Minimum Value : " + tree.findMin(tree.root).data);
                    break;

                case 6:
                    System.out.println("Maximum Value : " + tree.findMax(tree.root).data);
                    break;

                case 7:
                    System.out.println("\n======================================");
                    System.out.println("          TREE STATISTICS");
                    System.out.println("======================================");

                    System.out.println("Total Nodes : " + tree.countNode(tree.root));
                    System.out.println("Sum of Nodes : " + tree.sumNodes(tree.root));
                    System.out.println("Height : " + tree.height(tree.root));
                    System.out.println("Minimum Value : " + tree.findMin(tree.root).data);
                    System.out.println("Maximum Value : " + tree.findMax(tree.root).data);

                    System.out.println("======================================");
                    break;

                case 8:
                    System.out.println("\n======================================");
                    System.out.println(" Thank You for Using");
                    System.out.println(" Binary Tree & BST Toolkit");
                    System.out.println("======================================");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice.");
                    break;
            }
        }
    }
}
