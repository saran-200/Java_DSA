package Pratical;
class node{
	int data;
	node next;
	node(int data){
		this.data=data;
	}
}
class operation{
	
	node front,rear;
	public void insert(int data) {
		node n =new node(data);
		if(front ==null) {
			front=n;
			rear=n;
		}else {
			rear.next=n;
			rear=n;
		}
	}
	public void display() {
		node temp;
		temp =front;
		while(temp!=null) {
			System.out.println(temp.data+" ");
			temp=temp.next;
		}
	}
	
}
public class Queue {
	public static void main(String[] ar) {
		operation o = new operation();
		o.insert(10);
		o.insert(20);
		o.insert(30);
		o.insert(40);
		o.display();
		
	}
}
