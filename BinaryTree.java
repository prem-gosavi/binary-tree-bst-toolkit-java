import java.util.Queue;
import java.util.LinkedList;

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

    public int height(Node root){
        if(root == null){
            return 0;
        }

        int leftheight = height(root.left);
        int rightheight = height(root.right);

        return Math.max(leftheight, rightheight) + 1;
    }

    public int countLeafNoded(Node root){
        if(root == null){
            return 0;
        }
        if(root.left == null & root.right == null){
            return 1;
        }

        int left = countLeafNoded(root.left);
        int right = countLeafNoded(root.right);

        return left + right;

    }

    public int countInternalNodes(Node root){
        if(root == null){
            return 0;
        }

        if(root.left == null & root.right == null){
            return 0;
        }

        int left = countInternalNodes(root.left);
        int right = countInternalNodes(root.right);

        return left + right + 1;
    }

    public int maxValue(Node root){
        if(root == null){
            return Integer.MIN_VALUE;
        }

        int leftMax = maxValue(root.left);
        int rightMax = maxValue(root.right);

        return Math.max(root.data, Math.max(leftMax, rightMax));
    }

    public int minValue(Node root){
        if(root == null){
            return Integer.MAX_VALUE;
        }

        int leftMin = minValue(root.left);
        int rightMIn = minValue(root.right);

        return Math.min(root.data, Math.min(leftMin, rightMIn));
    }

    public boolean search(Node root, int key){
     if(root == null){
        return false;
     }
     if(root.data == key){
        return true;
     }

     if(search(root.left, key)){
        return true;
     }
     return search(root.right, key);
    }

    public void levelOrder(Node root){
        if(root == null){
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node currNode = q.remove();
            System.out.print(currNode.data + " ");
            if(currNode.left != null){
                q.add(currNode.left);
            }

            if(currNode.right != null){
                q.add(currNode.right);
            }
        }
    }

    static class TreeInfo{
        int height;
        int diameter;

        TreeInfo(int height, int diameter){
            this.height = height;
            this.diameter = diameter;
        }
    }

    public TreeInfo diameter(Node root){
        if(root == null){
            return new TreeInfo(0, 0);
        }

        TreeInfo left = diameter(root.left);
        TreeInfo right = diameter(root.right);

        int myHeight = Math.max(left.height, right.height) + 1;  
        
        int selfdiameter = left.height + right.height + 1;

        int myDiameter = Math.max(selfdiameter, Math.max(left.diameter, right.diameter));

        return new TreeInfo(myHeight, myDiameter);
    }

    public Node insert (Node root, int data){
        if(root == null){
            root = new Node(data);
        }

        if(data < root.data){
            root.left = insert(root.left, data);
        }
        else if(data > root.data){
            root.right = insert(root.right, data);
        }

        return root;
    }

    public boolean searchBST(Node root, int Key){
        if(root == null){
            return false;
        }

        if(root.data == Key){
            return true;
        }
        if(root.data > Key){
            return search(root.left, Key);
        }

        return search(root.right, Key);
    }

    public Node findMin(Node root){
        if(root == null){
            return null;
        }

        if(root.left == null){
            return root;
        }

        return findMin(root.left);
    }

    public Node findMax(Node root){
        if(root == null){
            return null;
        }

        if(root.right == null){
            return root;
        }

        return findMax(root.right);
    }

    public Node delete(Node root,int val){
        if(root == null){
            return null;
        }
        if(val < root.data){
            root.left = delete(root.left, val);
        }else if(val > root.data){
            root.right = delete(root.right, val);
        }
        else{
            //case 1 - No Child
            if(root.left == null && root.right == null){
                return null;
            }

            //case 2 - One Child
            if(root.left == null){
                return root.right;
            }
            if(root.right == null){
                return root.left;
            }

            //case 3 - Two Children
            Node successor = inorderSuccessor(root.right);
            root.data = successor.data;
            root.right = delete(root.right, successor.data);
        }
        return root;
    }

    public Node inorderSuccessor(Node root){
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }
}
