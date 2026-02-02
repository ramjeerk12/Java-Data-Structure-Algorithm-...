import java.util.*;
public class Bfs{
    static class Edge {
        int src;
        int dest;
        int wt;
        Edge(int s, int d, int wt){
            this.src = s;
            this.dest = s;
            this.wt = wt;
        }
    }
    public static void bfs(ArrayList<Edge>graph[]){
        Queue<Integer> q = new LinkedList<>();
        boolean vis[]= new boolean[graph.length];
        q.add(0);
        while(!q.isEmpty()){
            int curr = q.remove();
            if(!vis[curr]){
                System.out.print(curr+" ");
                vis[curr]= true;
                for(int i= 0; i< graph[curr].size(); i++){
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
        
    }

    //bfs alternative method
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> arr = new ArrayList<>();
        boolean vis[]= new boolean[adj.size()];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        while(!q.isEmpty()){
            int curr = q.remove();
            if(!vis[curr]){
                arr.add(curr);
                vis[curr]= true;
                for(int i= 0; i< adj.get(curr).size(); i++){
                    int dest = adj.get(curr).get(i);
                    q.add(dest);
                }
            }
        }
        return arr;
    }

    public static void main(String args[]){
        int v= 5;
        ArrayList<Edge>graph[] = new ArrayList[v];
        for(int i = 0; i< v; i++){
            graph[i] = new ArrayList<>();  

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

        // for(int i= 0; i< graph[1].size(); i++){
        //     System.out.print(graph[1].get(i)+" ");

        // }
        System.out.println();
        bfs(graph);
        

    }
    
}