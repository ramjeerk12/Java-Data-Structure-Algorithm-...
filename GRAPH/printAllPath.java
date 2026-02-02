import java.util.*;
public class printAllPath{
    static class Edge {
        int src;
        int dest;
        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }

    public static void allPath(ArrayList<Edge>[]graph, int src, int dest, String path){
        if(src==dest){
            System.out.println(path+src);
            return;
        }
        for(int i= 0; i< graph[src].size(); i++){
            Edge e = graph[src].get(i);
            allPath(graph, e.dest, dest, path+src);
        }
    }
    public static void main(String args[]){
        int v = 5;
        ArrayList<Edge>[]graph = new ArrayList[v];
        for(int i= 0; i< graph.length; i++){
            graph[i]= new ArrayList<>();
        }
        graph[0].add(new Edge(0,1)); 
        graph[1].add(new Edge(1,0)); 
        graph[1].add(new Edge(1,2));
        graph[1].add(new Edge(1,3));
        graph[2].add(new Edge(2,3));
        graph[2].add(new Edge(2,4));
        graph[2].add(new Edge(2,1)); 
        graph[3].add(new Edge(3,1)); 
        graph[3].add(new Edge(3,2));
        graph[4].add(new Edge(4,2));

       allPath(graph,0,4,"");
    }
}