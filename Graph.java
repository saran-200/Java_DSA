package Pratical;
import java.util.*;
class Grp{
	ArrayList<ArrayList<Integer>> list =new ArrayList<>();
	public Grp(int val) {
		for(int i=0;i<val;i++) {
			list.add(new ArrayList<Integer>());
		}
	}
	public void insert(int u,int v) {
		list.get(u).add(v);
		list.get(v).add(u);
	}
	public void disp() {
		for(int i=0;i<list.size();i++) {
			System.out.println("Element in list :"+i);
			for(int val:list.get(i)) {
				System.out.println(val+"  ");
			}
		}
	}
}
public class Graph {
	public static void main(String[] args) {
			Grp g =new Grp(5);
			g.insert(0,1);
			g.insert(0,3);
			g.insert(1,2);
			g.insert(1,3);
			g.insert(2,4);
			g.insert(3,4);
			g.disp();
	}
}