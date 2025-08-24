package Pratical;
class Lnode{
	int data;
	Lnode next;
	Lnode prev;
	public Lnode(int d) {
		data=d;
		next=null;
		prev=null;
	}
	
}
class Opera{
	Lnode head=null,tail=null;
	public void insert(int data) {
		Lnode n=new Lnode(data);
		if(head==null) {
			head=n;
			tail=n;
		}else {
			tail.next=n;
			n.prev=tail;
			tail=n;
			
		}
		
	}
	public void insertBeg(int data) {
		Lnode n =new Lnode(data);
		n.next=head;
		head.prev=n;
		head=n;
	}
	
	public void disp() {
		Lnode temp=tail;
		while(temp!=null) {
				System.out.println(temp.data+" ");
				temp=temp.prev;
		}
	}

}
public class LinkedList {

	public static void main(String[] args) {
			Opera o =new Opera();
			o.insert(10);
			o.insert(20);
			o.insert(30);
			o.insert(40);
			o.insertBeg(5);
//			o.insertMid(25,3);
			o.disp();

	}

}
