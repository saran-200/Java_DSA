package Pratical;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
class Operations{
	ArrayList<ArrayList<Integer>> list =new ArrayList<>();
	public Operations(int data) {
		for(int i=0;i<data;i++) {
			list.add(new ArrayList<Integer>());
		}
	}
	public void insert(int v,int u) {
		list.get(v).add(u);
		list.get(u).add(v);
	}
	public  void disp() {
		for(int i=0;i<list.size();i++) { // row
			System.out.println("Elements of :" + i);
			for(int j=0;j<list.get(i).size();j++) { // column 
				System.out.println(list.get(i).get(j));
			}
		}
	}
	public void bfs(int  v) {
		Queue <Integer> q =new LinkedList<>();
		boolean visited[] = new boolean[list.size()];
		
		q.add(v);
		visited[v]=true;
		
		while(q.size()!=0) {
			int ver =q.remove();
			System.out.print(ver+" ");
			for(int i=0;i<list.get(ver).size();i++) {
				int av=list.get(ver).get(i);
				if(!visited[av]) {
					q.add(av);
					visited[av]=true;
				}
			}
			
		}
		
		
		
	}
	public void dfs(int  v) {
		Stack<Integer> q =new Stack<>();
		boolean visited[] = new boolean[list.size()];
		
		q.add(v);
		visited[v]=true;
		
		while(q.size()!=0) {
			int ver =q.pop();
			System.out.print(ver+" ");
			for(int i=0;i<list.get(ver).size();i++) {
				int av=list.get(ver).get(i);
				if(!visited[av]) {
					q.add(av);
					visited[av]=true;
				}
			}
			
		}
		
		
		
	}
}

public class Graph1 {

	public static void main(String[] args) {
		Operations o =new Operations(5);
		o.insert(0,1);
		o.insert(0,3);
		o.insert(1,2);
		o.insert(1,3);
		o.insert(2,4);
		o.insert(3,4);
//		o.disp();
		System.out.println(":::::::::BFS:::::::");
		o.bfs(0);
		System.out.println();
		System.out.println(":::::::::DFS:::::::");
		o.dfs(0);
	}

}
