package Pratical;

import java.io.*;
import java.util.*;
public class Solutions {
static class Node{
    int data;
    Node right,left;
    public  Node(int data){
        this.data=data;
    }
}
    Node root ;
    public static  Node insert(Node root, int data){
        // Node n=new Node(data);
        if(root==null){
            return new Node(data);
        }else{
            if(data < root.data){
                root.left=insert(root.left,data);
            }else if(data > root.data){
                root.right=insert(root.right,data);
            }
            return  root;
        }
    }

     static Node Trim(Node root ,int low ,int high ){
        if(root==null){
            return null;
        }
        if(root.data > high){
            return Trim(root.left,low,high);
        }
        if(root.data < low){
            return Trim (root.right,low,high);
        }
        root.left=Trim(root.left,low,high);
        root.right=Trim(root.right,low,high);
        
        return root;
    }
    public static  void buildorder(Node root, StringBuilder sb){
        if(root==null){
            return;
        }
        sb.append(root.data).append(" ");
        buildorder(root.left,sb);
        buildorder(root.right,sb);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        Node root =null; /////////////////////////
        for(int i=0;i<n;i++){
            root=insert(root,sc.nextInt());
        }
        int low=  sc.nextInt();
        int high = sc.nextInt();
        Node tr= Trim(root,low,high);
        StringBuilder sb=new StringBuilder();
        buildorder(tr ,sb);
        if(sb.length()>0){
           System.out.println(sb.toString().trim());
        }
    }
}
