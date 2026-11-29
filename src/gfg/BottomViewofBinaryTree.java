package gfg;
//https://www.geeksforgeeks.org/problems/bottom-view-of-binary-tree/1
import java.util.*;
class Node6 {
    int data;
    Node6 left;
    Node6 right;

    Node6(int val) {
        data = val;
        left = right = null;

    }
}




class Pair2{
    int val;
    Node6 n;

    Pair2(int val, Node6 Node6){
        this.val=val;
        this.n=Node6;
    }
}
class Solution {
    public ArrayList<Integer> bottomView(Node6 root) {
        // code here
        Map<Integer, Node6> map=new TreeMap<>();
        ArrayList<Integer>al=new ArrayList<>();
        Queue<Pair2> q=new LinkedList<>();


        // Map<Integer, Node6>map=new TreeMap<>();

        q.add(new Pair2(0, root));

        while(!q.isEmpty()){
            Pair2 p=q.poll();

            int val=p.val;
            Node6 n=p.n;

            map.put(val,n);

            if(n.left!=null) q.add(new Pair2(val-1, n.left));
            if(n.right!=null) q.add(new Pair2(val+1,n.right));

        }

        for(Node6 n:map.values()){
            al.add(n.data);
        }

        return al;

    }
}












public class BottomViewofBinaryTree {
    
}
