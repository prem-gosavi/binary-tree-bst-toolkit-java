/*
 * Binary Tree & BST Toolkit
 * Node Class
 * Stores data and references to left and right child.
 */
package src;
public class Node {

    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}