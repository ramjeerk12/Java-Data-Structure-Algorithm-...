import java.util.*;
public class Prims {
    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s, int d,int wt){
            this.src = s;
            this.dest = d;
            this.wt = wt;
        }
    }
    static class Pair implements Comparable<Pair> {
        int v;
        int cost;
        public Pair(int v,int c ){
            this.v = v;
            this.cost =c;
        }
        @Override
        public int compareTo(Pair p2){
            return this.cost-p2.cost;
        }
    }

    public static void Prims(ArrayList<Edge>[]graph){
        boolean vis[]= new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(0,0));
        int finalCost = 0;
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            if(!vis[curr.v]){
                vis[curr.v]= true;
                finalCost+=curr.cost;
                for(int i= 0; i<graph[curr.v].size(); i++){
                    Edge e = graph[curr.v].get(i);
                    pq.add(new Pair(e.dest,e.wt));



                }
            }

            

        }
        System.out.print(finalCost);
    }

        public static void main(String args[]){
            int v= 5;
            ArrayList<Edge>[]graph = new ArrayList[v];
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

            Prims(graph);

        }

    
}