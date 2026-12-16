import java.util.*;

public class DirectedGraphCycle {

    public static class Edge{
        int src;
        int dest;
        int wt;
        Edge(int src, int dest, int wt){
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public static boolean isCycle(ArrayList<Edge> graph[]){
        boolean visited[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];

        for(int i = 0; i < graph.length; i++){
            if (!visited[i]) {
                if (isCycleUtil(graph,visited,stack,i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isCycleUtil(ArrayList<Edge> graph[], boolean visited[], boolean stack[], int curr){
        stack[curr] = true;
        visited[curr] = true;

        for(int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if (stack[e.dest] == true) {
                return true;
            }
            if (!visited[e.dest] && isCycleUtil(graph, visited, stack, e.dest)) {
                return true;
            }
        }

        stack[curr] = false;
        return false;
    }

    public static void main(){
        
        int v = 5;

        @SuppressWarnings("unchecked")
        ArrayList<Edge> [] graph = new ArrayList[v];
        
        for(int i = 0; i < v; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 3, 1));

        graph[3].add(new Edge(3, 1, 1));

        // graph[1].add(new Edge(1, 0, 5));
        // graph[1].add(new Edge(1, 2, 1));
        // graph[1].add(new Edge(1, 3, 3));

        // graph[2].add(new Edge(2, 1, 1));
        // graph[2].add(new Edge(2, 3, 1));
        // graph[2].add(new Edge(2, 4, 2));

        // graph[3].add(new Edge(3, 1, 3));
        // graph[3].add(new Edge(3, 2, 1));

        // graph[4].add(new Edge(4, 2, 2));

        // Neibours of 2

        for(int i = 0; i < graph[2].size(); i++){
            Edge e = graph[2].get(i);
            System.out.println(e.dest);
        }

        System.out.println(isCycle(graph));
    }
}
