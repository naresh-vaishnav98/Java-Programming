import java.util.*;

public class MotherVertex {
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

    public static void dfs(ArrayList<Edge> graph[], int curr, boolean visited[]){
        visited[curr] = true;
        for(int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if (!visited[e.dest]) {
                dfs(graph, e.dest, visited);
            }
        }
    }

    public static int motherVertex(ArrayList<Edge> graph[], int v){
        boolean visited[] = new boolean[graph.length];
        int candidate = -1;

        for(int i = 0; i < v; i++){
            if (!visited[i]) {
                dfs(graph, i, visited);
                candidate = i;
            }
        }

        visited = new boolean[v];
        dfs(graph, candidate, visited);
        for(int i = 0; i < v; i++){
            if (!visited[i]) {
                return -1;
            }
        }
        return candidate;
    }


    public static void main(String args[]){
        int v = 5;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[] = new ArrayList[v];
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 2, 1));
        graph[0].add(new Edge(0, 3, 1));
        
        graph[1].add(new Edge(1, 0, 1));

        graph[2].add(new Edge(2, 1, 1));

        graph[3].add(new Edge(3, 4, 1));

        System.out.println(motherVertex(graph, v));

    }
}
