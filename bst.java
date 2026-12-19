import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        bst b =new bst();
        node root =null;
        System.out.println(" enter 10 values:");
            for(int i=0;i <10;i++){
            int val =sc.nextInt();
            root = b.addend(root,val);
            }
            b.inorder(root);
    }
}
class node{
    int data;
    node right;
    node left;
    node(int val){
        this.data =val;
        this.right =null;
        this .left =null;
    }
}
class bst{
    node addend(node root,int val){
        if(root ==null){
            node n1=new node(val);
            root =n1;
        }
        else if(val<root.data){
            root.left =addend(root.left,val);
        }
        else if(val>root.data){
            root.right =addend(root.right,val);
        }
        return  root;
    }
  void inorder( node root){
      if(root!=null){
          inorder(root.left);
          System.out.println(root.data  + " ");
          inorder(root.right);
      }
  }  

}
