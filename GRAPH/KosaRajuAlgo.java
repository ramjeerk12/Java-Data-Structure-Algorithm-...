import java.util.*;
public class KosaRajuAlgo {
    static class Edge {
        int src;
        int dest;
        public Edge(int src, int dest){
            this.src= src;
            this.dest= dest;
        }
    }

    public static void kosaRaju(ArrayList<Edge>graph[], int v){
        Stack <Integer> s = new Stack<>();
        boolean vis[] = new boolean[v];
        for(int i= 0; i<v; i++){
            if(!vis[i]){
                topSort(graph, i, vis,s);
            }
        }
        ArrayList<Edge> transpose[]= new ArrayList[v];
        for(int i= 0; i< graph.length; i++){
            vis[i]=false;
            transpose[i]= new ArrayList<>();
        }
        for(int i= 0; i<v; i++){
            for(int j= 0; j< graph[i].size(); j++){
                Edge e = graph[i].get(j);
                transpose[e.dest].add(new Edge(e.dest, e.src));
            }
        }
        while(!s.isEmpty()){
            int curr = s.pop();
            if(!vis[curr]){
                System.out.println(curr );
                dfs(transpose, curr, vis);
                System.out.println();
            }

        }
    }

    public static void topSort(ArrayList<Edge>graph[],int curr, boolean vis[], Stack<Integer>s){
        vis[curr]=true;
        for(int i= 0; i< graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]){
                topSort(graph, e.dest, vis, s);

            }
        }
        s.push(curr);

    }

    public static void dfs(ArrayList<Edge> graph[],int curr, boolean vis[] ){
        vis[curr]= true;
        for(int i= 0; i< graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]){

                dfs(graph, e.dest, vis);
            }
        }
    }
    public static void main(String args[]){
        int v= 5;
        ArrayList<Edge> graph[]= new ArrayList[v];
        for(int i= 0; i< v; i++){
            graph[i]= new ArrayList<>();
        }
        graph[0].add(new Edge(0, 3));
        graph[0].add(new Edge(0,2));
        graph[1].add(new Edge(1, 0));
        graph[2].add(new Edge(2,1));
        graph[3].add(new Edge(3,4));

        kosaRaju(graph, v);

    }
}