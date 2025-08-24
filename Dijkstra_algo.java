package Pratical;

public class Dijkstra_algo {
	public static void main(String[] args) {
		int graph[][] = new int[][] { { 0, 2, 0, 6, 0 },
            { 2, 0, 3, 8, 5 },
            { 0, 3, 0, 0, 7 },
            { 6, 8, 0, 0, 9 },
            { 0, 5, 7, 9, 0 } };
         dijs(graph,0);
         
	}
	private static void dijs(int[][] graph, int src) {
		int n=graph.length;
		int dist[] = new int[n]; // to store the difference 
		boolean b[] = new boolean[n];
		for(int i=0;i<n;i++) {
			dist[i]=Integer.MAX_VALUE;
			b[i]=false;
		}
		dist[0]=0; // source start from zero
		for(int count =0;count<n;count++) {
			int u=mindis(dist,b);
			b[u]=true;
			for(int i=0;i<n;i++) {
				if(!b[i] && graph[u][i]!=0 && dist[u]!=Integer.MAX_VALUE 
						&& dist[u]+graph[u][i]<dist[i]) {
					dist[i]=dist[u]+graph[u][i];
				}
			}
			
		}
		printSPath(dist,n);
	}

	private static void printSPath(int[] dist, int n) {
		System.out.println("::Distance of ::");
		for(int i=0;i<n;i++) {
			System.out.println(i+"---->"+dist[i]);
		}
	}

	private static int mindis(int[] dist, boolean[] b) {
		int min=Integer.MAX_VALUE,idx=-1;
		for(int i=0;i<dist.length;i++) {
			if(b[i]==false && dist[i]<min) {
				min=dist[i];
				idx=i;//
			}
		}
		return idx;
	}

}
