import java.util.*;
public class CycleDetection{
    static class Edge {
        int src;
        int dest;
        int wt;
        Edge(int s, int d, int wt){
            this.src = s;
            this.dest = d;
            this.wt = wt;
        }
    }

    public static boolean detectCycle(ArrayList<Edge>graph[]){
        boolean vis[]= new boolean[graph.length];
        for(int i = 0; i< graph.length; i++){
            if(!vis[i]){
                detectCycleUtil(graph, vis, i, -1);
            }
            
        }
        return true;
    }

    public static boolean detectCycleUtil(ArrayList<Edge>[]graph,boolean vis[], int curr, int par){
        vis[curr]= true;
        for(int i= 0; i< graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dest] && detectCycleUtil(graph, vis, e.dest, curr)) return true;
            else if(vis[e.dest] && e.dest != par) return true;
        }
        return false;
    }

    public static void main(String args[]){
        int v= 5;
        ArrayList<Edge> graph[]= new ArrayList[v];
        for(int i = 0; i< v; i++){
            graph[i]= new ArrayList<>();
        }
        graph[0].add(new Edge(0,1,5)); 
        graph[1].add(new Edge(1,0,5)); 
        graph[1].add(new Edge(1,2,1));
        graph[1].add(new Edge(1,3,3));
        graph[2].add(new Edge(2,3,1));
        // graph[2].add(new Edge(2,4,4));
        graph[2].add(new Edge(2,1,1)); 
        graph[3].add(new Edge(3,1,3)); 
        graph[3].add(new Edge(3,2,1));
        // graph[4].add(new Edge(4,2,4));

        boolean result=detectCycle(graph);
        System.out.println(result);

    }

}