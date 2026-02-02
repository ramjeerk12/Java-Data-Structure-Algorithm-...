public class TopLogicalSortDfs{
    static class Edge{
        int src;
        int dest;
        Edge(int s, int d){
            this.src =s;
            this.dest = d;
        }
    }

    public static void topSort (ArrayList<Edge>[]graph){
        boolean vis[]= new boolean[graph.length];
        Stack<Integer> s= new Stack<>();
        for(int i= 0; i< graph.length; i++){
            if(!vis[i]){
                topSortUtil(graph,i , vis, stack);
            }

        }
        while(!s.isEmpty()){
            System.out.println(s.pop()+" ");
        }
    }

    public static void topSortUtil(ArrayList<Edge>[]graph, int curr, boolean vis[], stack){
        vis[curr]= true;
        for(int i= 0; i< graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]){
                topSortUtil(graph,e.dest, vis, s);
            }
        }
        s.push(curr);

    }

    public static void main(String args[]){
        int v= 5;
        ArrayList<Edge>graph[]= new ArrayList[v];
        for(int i= 0; i< graph.length; i++){
            graph[i]= new ArrayList<>();
        }
        graph[0].add(new Edge())
        //create karna hai 
    }


}