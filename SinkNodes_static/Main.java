import java.util.*;
class Sink_node{
    int V;
    ArrayList<ArrayList<Integer>> adj;
    public Sink_node(int V){
        this.V = V;
        adj = new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
    }
    public void addEdge(char u, char v){
            adj.get(u-'A').add(v-'A');
    }
    public int sinkNode(){
        int sink_ctr = 0;
        for(int i=0;i<V;i++){
            if(adj.get(i).isEmpty()){
                sink_ctr++;
            }
        }
        return sink_ctr;
    }
}

public class Main{
    public static void main(String[] args){
        Sink_node graph = new Sink_node(5);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('A','E');
        graph.addEdge('B','D');
        graph.addEdge('C','D');
        graph.addEdge('C','E');
        System.out.println("Number of Sink Nodes: "+ graph.sinkNode());
    }
}