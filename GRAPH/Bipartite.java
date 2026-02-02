import java.util.*;
public class Bipartite {
    static class Edge {
        int src;
        int dest;
        int wt;
        Edge(int s,  int d,int wt){
            this.src = s;
            this.dest =d;
            this.wt = wt;

        }
    }
    public static boolean isBipartite(ArrayList<Edge>graph[]){
        int col[]= new int[graph.length];
        for(int i= 0; i<col.length; i++){
            col[i]=-1;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i= 0; i< graph.length; i++){
            if(col[i]==-1){
                col[i]=0;
                q.add(i);
                while(!q.isEmpty()){
                    int curr = q.remove();
                    for(int j= 0; j< graph[curr].size(); j++){
                        Edge  e= graph[curr].get(j);
                        if(col[e.dest]==-1){
                            int nextCol= col[curr]==0?1:0;
                            q.add(e.dest);
                            col[e.dest]= nextCol;
                        } else if(col[curr]==col[e.dest]){
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static void main(String args[]){
        int v= 5;
        ArrayList<Edge>graph[]= new ArrayList[v];
        for(int i= 0; i< v; i++){
            graph[i]=new ArrayList<>();
        }
        graph[0].add(new Edge(0,1,5)); 
        graph[1].add(new Edge(1,0,5)); 
        graph[1].add(new Edge(1,2,1));
        graph[1].add(new Edge(1,3,3));
        graph[2].add(new Edge(2,3,1));

        graph[2].add(new Edge(2,1,1)); 
        graph[3].add(new Edge(3,1,3)); 
        graph[3].add(new Edge(3,2,1));
       

        System.out.println(isBipartite(graph));


    }
}