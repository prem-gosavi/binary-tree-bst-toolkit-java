import java.util.*;
public class BinaryTree {
    //variable
    Node root;   
    
    public void createSampleTree(){
           
        root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);


    }

    public void preorder(Node root){
        if(root == null){
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public void inorder(Node root){
        if(root == null){
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public void postorder(Node root){
        if(root == null){
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    public int countNode(Node root){
        if(root == null){
            return 0;
        }

        int left = countNode(root.left);
        int right = countNode(root.right);

        return left + right + 1;
    }

    public int sumNodes(Node root){
        if(root == null){
            return 0;
        }

        int left = sumNodes(root.left);
        int right = sumNodes(root.right);

        return left + right + root.data;
    }
}
