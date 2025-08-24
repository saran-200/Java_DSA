package Pratical;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
class Grhp{
	ArrayList<ArrayList<Integer>> li = new ArrayList<>();
	public Grhp(int data) {
		for(int i=1;i<=data;i++) {
			li.add(new ArrayList<>());
		}
	}
	public void insert(int u ,int v) {
		li.get(u).add(v);
		li.get(v).add(u);
		 
	}
	public void adjecent() {
		for(int i=0;i<li.size();i++) {
			System.out.println("Elements in : "+i);
			for(int val : li.get(i)) {
				System.out.println(val);
			}
		}
	}
	public void BFS(int v) {
		Queue<Integer> q = new LinkedList<>();
		boolean vis []= new boolean [li.size()];
		
		q.add(v);
		vis[v]=true;
		while(q.size()!=0) {
				int  ver= q.remove();
				System.out.print(ver+" ");
				for(int i=0;i<li.get(ver).size();i++) {
					int sabari=li.get(ver).get(i);
					if(!vis[sabari]) {
						q.add(sabari);
						vis[sabari]=true;
					}
				}
		}
		
	}
	public void DFS(int v) {
		Stack<Integer> q = new Stack<>();
		boolean vis []= new boolean [li.size()];
		
		q.add(v);
		vis[v]=true;
		while(q.size()!=0) {
				int  ver= q.pop();
				System.out.print(ver+" ");
				for(int i=0;i<li.get(ver).size();i++) {
					int sabari=li.get(ver).get(i);
					if(!vis[sabari]) {
						q.add(sabari);
						vis[sabari]=true;
					}
				}
		}
		
	}
}
public class Graph2 {
	public static void main(String[] args) {
		Grhp g = new Grhp(5);
		g.insert(0,1);
		g.insert(0,3);
		g.insert(1,2);
		g.insert(1,3);
		g.insert(2,4);
		g.insert(3,4);
//		g.adjecent();
		g.BFS(0);
		System.out.println();
		g.DFS(0);

	}

}
