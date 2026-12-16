import java.util.*;

public class TopologicalSorting {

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

    public static void topologicalSort(ArrayList<Edge> graph[], int curr){
        boolean visited[] = new boolean[graph.length];
        Stack<Integer> s = new Stack<>();

        for(int i = 0; i < graph.length; i++){
            if (!visited[i]) {
                topologicalSortUtil(graph, i, visited, s);
            }
        }

        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
    }

    public static void topologicalSortUtil(ArrayList<Edge>graph[], int curr, boolean visited[], Stack<Integer> s){
        visited[curr] = true;

        for(int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if (!visited[e.dest]) {
                topologicalSortUtil(graph, e.dest, visited, s);
            }
        }
        s.add(curr);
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

        System.out.println();
        topologicalSort(graph, 0);
    }
}
