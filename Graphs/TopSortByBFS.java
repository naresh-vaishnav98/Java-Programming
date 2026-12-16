import java.util.*;
import java.util.LinkedList;

public class TopSortByBFS {

    public static class Edge{
        int src;
        int dest;
        int wt;

        public Edge(int src, int dest, int wt){
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public static void inDegree(ArrayList<Edge> graph[], int indegree[]){
        for(int i = 0; i < graph.length; i++){
            for(int j = 0; j < graph[i].size(); j++){
                Edge e = graph[i].get(j);
                indegree[e.dest]++;
            }
        }
    }

    public static void topSortBFS(ArrayList<Edge> graph[]){
        int indegree[] = new int[graph.length];
        Queue<Integer> q = new LinkedList<>();

        inDegree(graph,indegree);

        for(int i = 0; i < indegree.length; i++){
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        while (!q.isEmpty()) {
            int curr = q.remove();
            System.out.println(curr + " ");

            for(int i = 0; i < graph[curr].size(); i++){
                Edge e = graph[curr].get(i);
                indegree[e.dest]--;
                if (indegree[e.dest] == 0) {
                    q.add(e.dest);
                }
            }
        }
        System.out.println();
    }
    public static void main(String args[]){
        int v = 6;

        @SuppressWarnings("unchecked")
        ArrayList<Edge> [] graph = new ArrayList[v];
        
        for(int i = 0; i < v; i++){
            graph[i] = new ArrayList<>();
        }

        // graph[0].add(new Edge(0, 1, 1));
        // graph[0].add(new Edge(0, 2, 1));

        // graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 3, 1));

        graph[3].add(new Edge(3, 1, 1));

        graph[4].add(new Edge(4, 0, 1));
        graph[4].add(new Edge(4, 1, 1));

        graph[5].add(new Edge(5, 0, 1));
        graph[5].add(new Edge(5, 2, 1));

        // Neibours of 2

        for(int i = 0; i < graph[5].size(); i++){
            Edge e = graph[5].get(i);
            System.out.println(e.dest);
        }

        topSortBFS(graph);
    }
}
