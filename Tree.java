package Day12;


class Node{
    int data;
    Node left;
    Node right;
    Node (int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}
public class Tree {
    int idx=-1;
    public Node buildtree(int nodes[]){
        idx++;
        if(nodes[idx]==-1){
            return null;
        }
        Node nn=new Node(nodes[idx]);
        nn.left=buildtree(nodes);
        nn.right=buildtree(nodes);
        return nn;
    }    
    public void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+"->");
        preorder(root.left);
        preorder(root.right);

    }
    public void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+"->");
        inorder(root.right);
    }
    public void postorder(Node root){
        if(root==null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+"->");
    }
    public int count(Node root){
        if(root==null){
            return 0;
        }
        return count(root.left) + count(root.right)+1;
    }
    public int count1(Node root){
        if(root==null){
            return 0;
        }
        return count1(root.left) + count1(root.right)+root.data;
    }
    
    public static void main(String args[]){
        int nodes[]={1,3,4,-1,-1,5,-1,-1,3,-1,6,-1,7,-1,-1};
        Tree ob=new Tree();
        Node root=ob.buildtree(nodes);
        System.out.println(root.data);
        ob.preorder(root);
        System.out.println();
        ob.inorder(root);
        System.out.println();
        ob.postorder(root);
        System.out.println();
        System.out.println(ob.count(root));
        System.out.println(ob.count1(root));
    }
}
