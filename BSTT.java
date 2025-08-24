package Pratical;
class Tnode{
	int data;
	Tnode left,right;
	public Tnode(int d) {
		data=d;
	}
}
class Ope{
	Tnode root;
	public void insert(int data) {
		Tnode n =new Tnode(data);
		if(root==null) {
			root=n;
		}else {
			Tnode current =root;
			while (true) {
	             if (data < current.data) {
	                 if (current.left == null) {
	                     current.left = n;
	                     break;
	                 } else {
	                     current = current.left;
	                 }
	             } else if (data>current.data) {
	                 if(current.right==null) {
	                	 	current.right=n;
	                	 	break;
	         
	                 }
	             }
	         
			 }
		}
	}
	public void inOrder(Tnode root) {
		if(root==null) {
			return;
		}
		inOrder(root.left);
		System.out.println(root.data);
		inOrder(root.right);
	}
	public void preOrder(Tnode root) {
		if(root==null) {
			return;
		}
		System.out.println(root.data);
		preOrder(root.left);
		preOrder(root.right);
	}
	public void postOrder(Tnode root) {
		if(root==null) {
			return;
		}
		postOrder(root.left);
		postOrder(root.right);
		System.out.println(root.data);
	}
}
public class BSTT {

	public static void main(String[] args) {
				Ope o =new Ope();
				o.insert(50);
				o.insert(20);
				o.insert(30);
				o.insert(60);
				o.insert(70);
				System.out.println("Inorder ::");
				o.inOrder(o.root);
				System.out.println("Preorder ::");
				o.preOrder(o.root);
				System.out.println("Postorder ::");
				o.postOrder(o.root);
	}

}
