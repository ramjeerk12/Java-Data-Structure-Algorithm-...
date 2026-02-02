import java.util.*;
public class HashPath{
    static class Edge {
        int src;
        int dest;
        int wt;
        Edge(int s, int d, int wt){
            this.src =s;
            this.dest= d;
            this.wt = wt;
        }
    }

    public static boolean hashPath(ArrayList<Edge> graph[], int src, boolean vis[], int dest){
        int curr = src;
        if(src == dest){
            return true;
        }
        vis[src]= true;
        for(int i= 0; i< graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dest] && hashPath(graph,e.dest, vis, dest)) return true;
        }
        return false;
    }


    public static void main(String args[]){
        int v = 5;
        ArrayList<Edge>graph[]= new ArrayList[v];
        boolean  vis[]= new boolean[v];
        for(int i= 0; i< v; i++){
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

       boolean result= hashPath(graph,0,vis,-1);
       System.out.println(result);



    }
}