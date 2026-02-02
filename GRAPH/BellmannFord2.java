import java.util.*;
public class BellmannFord2 {
    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s, int d, int wt){
            this.src= s;
            this.dest= d;
            this.wt= wt;
        }
    }

    public static void bellmannFord(ArrayList<Edge>graph, int src, int V){
        int dist[]= new int[V];
        for(int i= 0; i< dist.length; i++){
            if(i != src){
                dist[i]= Integer.MAX_VALUE;
            }
        }

        for(int i= 0; i< V-1; i++){
            for(int j= 0; j< graph.size(); j++){
                Edge e = graph.get(j);
                int u= e.src;
                int v =e.dest;
                int wt = e.wt;
                if(dist[u]!= Integer.MAX_VALUE && dist[u]+wt < dist[v]){
                    dist[v]= dist[u]+wt;
                }
            }
        }

        for(int i= 0; i<dist.length; i++){
            System.out.print(dist[i]+" ");
        }
    }

    public static void main(String args[]){
        ArrayList<Edge> graph = new ArrayList<>();
        graph.add(new Edge(0,1,5)); 
        graph.add(new Edge(1,0,5)); 
        graph.add(new Edge(1,2,1));
        graph.add(new Edge(1,3,3));
        graph.add(new Edge(2,3,1));
        graph.add(new Edge(2,4,4));
        graph.add(new Edge(2,1,1)); 
        graph.add(new Edge(3,1,3)); 
        graph.add(new Edge(3,2,1));
        graph.add(new Edge(4,2,4));
        bellmannFord(graph, 0, graph.size());

    }
}