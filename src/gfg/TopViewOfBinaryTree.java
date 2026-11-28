package gfg;

//https://www.geeksforgeeks.org/problems/top-view-of-binary-tree/1

import java.util.*;

class Node5 {
    int data;
    Node5 left, right;

    Node5(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
}

class Pair{
    int val;
    Node5 node;

    Pair(Node5 n, int v){
        this.val=v;
        this.node=n;
    }
}
public class TopViewOfBinaryTree {
    public ArrayList<Integer> topView(Node5 root) {

        Queue<Pair> q=new LinkedList<>();

        ArrayList<Integer>al=new ArrayList<>();
        Map<Integer, Node5>map=new TreeMap<>();
        while(!q.isEmpty()){
            Pair p=q.poll();
            int val=p.val;
            Node5 n=p.node;


            if(!map.containsKey(val)){
                map.put(val,n);
            }

            if(n.left!=null) q.add(new Pair(n.left,val-1));
            if(n.right!=null) q.add(new Pair(n.right,val+1));

        }

        for(Node5 n: map.values()){
            al.add(n.data);
        }
        return al;
    }
    }
