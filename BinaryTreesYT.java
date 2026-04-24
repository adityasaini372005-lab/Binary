import java.util.*;
public class BinaryTreesYT {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    static class BinaryTree{
       static int idx = -1;
        public static Node buildTree(int nodes[]){
           idx++;
           if(nodes[idx]==-1){
            return null;
           }
           Node newNode =new Node(nodes[idx]);
           newNode.left=buildTree(nodes);
           newNode.right=buildTree(nodes);
              return newNode;
        }
     }
     // Preorder treaverse

     public static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
        }
        // Inorder
        public static void inorder(Node root){
            if(root==null){
                return;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }
        // postorder
        public static void postorder(Node root){
            if(root==null){
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data+" ");
        }
       // level order traversal
       public static void levelOrder(Node root){
        if(root==null){
         return ;
        }   
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            Node currNode = q.remove();
            if(currNode == null){
                System.out.println();
                if(q.isEmpty()){  // if last node was null means all nodes are print in level order
                      break;
                }else{
                    q.add(null);
                }
            }else{
                System.out.println(currNode.data+" ");
                if(currNode.left !=null){
                q.add(currNode.left);
                }
                if(currNode !=null){
                    q.add(currNode.right);
                }
            }

        }
    }
    // Count of nodes in binary tree, by recursion formula- make a function , time complexity=O(n)
    public static int countOfNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftNodes = countOfNodes(root.left);
        int rightNodes = countOfNodes(root.right);

        return leftNodes + rightNodes+1;
    } 
    //sum of nodes
    public static int sumOfNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftSum=sumOfNodes(root.left);
        int rightSum=sumOfNodes(root.right);

        return leftSum + rightSum + root.data;
    }

    // height of the tree

    public static int height(Node root){
        if(root==null){
            return 0;
        }
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        
        int myHeight = Math.max(leftHeight,rightHeight) + 1;

        return myHeight;
    }
    public static void main(String[] args) {
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree =new BinaryTree();
        Node root=tree.buildTree(nodes);   
       //  preorder(root);
        //inorder(root);
      //   postorder(root);
      //levelOrder(root);
        // System.out.println(sumOfNodes(root));
      System.out.println(height(root));
    }
}
