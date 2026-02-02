import java.util.*;
public class BellmannFord{
    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s, int d, int wt){
            this.src= s;
            this.dest= d;
            this.wt = wt;
        }
    }
    public static void bellmannFord(ArrayList<Edge>graph[],int src){
        int dist[]= new int[graph.length];
        for(int i= 0; i<dist.length; i++){
            if( i != src){
                dist[i]= Integer.MAX_VALUE;

            }
        }
        int V = graph.length;
        for(int i= 0; i< V-1; i++){
            for(int j= 0; j<graph.length; j++){
                for(int k= 0; k<graph[j].size(); k++){
                    Edge e = graph[j].get(k);
                    int u= e.src;
                    int v= e.dest;
                    int wt = e.wt;
                    if(dist[u]+wt < dist[v]){
                        dist[v]= dist[u]+wt;
                    }
                }
            }
        }
        for(int i= 0; i< dist.length; i++){
            System.out.println(dist[i]);
        }
        System.out.println();
    }

    public static void main(String args[]){
        int v= 5;
        ArrayList<Edge>[]graph= new ArrayList[v];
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

        bellmannFord(graph,0);

    }
}