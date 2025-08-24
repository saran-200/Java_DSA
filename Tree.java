package Pratical;
class Node{
	
	int data;
	Node left;
	Node right;
	public Node(int data) {
		this.data=data;
		
		}
	
}
public class Tree {
		Node root;
		Tree(int data){
			root = new Node(data);
		}
		public  void insertLeft(Node root2,int data) {
			root2.left=new Node(data);
		}
		public  void insertRight(Node root2,int data) {
			root2.right=new Node(data);
		}
		 void preOrder(Node root) {
			if(root==null) {
				return;
			}
			System.out.println(root.data);
			preOrder(root.left);
			preOrder(root.right);
		}
		 void inOrder(Node root) {
			if(root==null) {
				return;
			}
			preOrder(root.left);
			System.out.println(root.data);
			preOrder(root.right);
		}
		 void postOrder(Node root) {
			if(root==null) {
				return;
			}
			preOrder(root.left);
			preOrder(root.right);
			System.out.println(root.data);
		}
		public static void main(String[] args) {
		Tree t = new Tree(1);
		t.insertLeft(t.root, 2);
		t.insertRight(t.root,3);
		t.insertLeft(t.root.left, 4);
		t.insertRight(t.root.right, 5);
		t.preOrder(t.root);
		
		
		
		
	}

}
