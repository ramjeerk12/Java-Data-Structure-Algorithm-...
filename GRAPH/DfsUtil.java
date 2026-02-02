import java.util.*;
public class DfsUtil {
    static class Edge {
        int src;
        int dest;
        int wt;
        Edge(int s, int d, int wt){
            this.src= s;
            this.dest = d;
            this.wt = wt;
        }
    }

    public static void dfsUtil (ArrayList<Edge>graph[], int src,boolean vis[]){
        int curr = src;
        System.out.print(curr+" ");
        vis[curr]= true;
        for(int i= 0; i< graph[curr].size();  i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]){
                dfsUtil(graph, e.dest, vis);
            }
        }
    }

    public static void dfs(ArrayList<Edge> graph[]){
        boolean vis[]= new boolean[graph.length];
        for(int i= 0; i< graph.length; i++){
            dfsUtil(graph, i, vis);
        }
    }

    public static void main(String args[]){
        int v = 5;
        ArrayList<Edge> graph[]= new ArrayList[v];
        for(int i= 0; i< graph.length; i++){
            graph[i]= new ArrayList<>();
        }

        graph[0].add(new Edge(0,1,5)); 
        graph[1].add(new Edge(1,0,5)); 
        graph[1].add(new Edge(1,2,1));
        graph[1].add(new Edge(1,3,3));
        graph[2].add(new Edge(2,3,1));
        graph[2].add(new Edge(2,4,4));
        graph[2].add(new Edge(2,1,1)); 
        graph[3].add(new Edge(3,1,3)); 
        graph[3].add(new Edge(3,2,1));
        graph[4].add(new Edge(4,2,4));

        dfs(graph);

    }
}