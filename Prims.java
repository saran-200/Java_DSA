package Pratical;
import java.io.*;
import java.lang.*;
import java.util.*;

class Prims {
    int minKey(int key[], Boolean mstSet[])
    {
    	//to intialize the min value
        int min = Integer.MAX_VALUE, min_index = -1;
        // to iterate the all vertex
        for (int v = 0; v < mstSet.length; v++)
        	// to check the condition about the status and the min weight
            if (mstSet[v] == false && key[v] < min) {
                min = key[v];
                min_index = v;
            }

        return min_index;
    }
    void printMST(int parent[], int graph[][])
    {
    	int sum=0;
        for (int i = 1; i < graph.length; i++) {
        	sum+=graph[parent[i]][i];
//            System.out.println(parent[i] + " - " + i + "\t"
//                               + graph[parent[i]][i]);
        }
        System.out.println("Sum: "+sum);
    }
    void primMST(int graph[][])
    {
        int Ver = graph.length;
        int parent[] = new int[Ver]; // constructed source
        int key[] = new int[Ver]; // weight
        Boolean mstSet[] = new Boolean[Ver]; // status 
        for (int i = 0; i < Ver; i++) {
            key[i] = Integer.MAX_VALUE;
            mstSet[i] = false;
        }
        key[0] = 0;
        parent[0] = -1;
        for (int count = 0; count < Ver - 1; count++) {
            int u = minKey(key, mstSet);
            mstSet[u] = true;
            for (int v = 0; v < Ver; v++)
                if (graph[u][v] != 0 && mstSet[v] == false
                    && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
        }
        printMST(parent, graph);
    }
    public static void main(String[] args)
    {
        Prims t = new Prims();
        int graph[][] = new int[][] { { 0, 2, 0, 6, 0 },
                                      { 2, 0, 3, 8, 5 },
                                      { 0, 3, 0, 0, 7 },
                                      { 6, 8, 0, 0, 9 },
                                      { 0, 5, 7, 9, 0 } };
        t.primMST(graph);
       
    }
}