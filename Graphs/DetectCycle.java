import java.util.*;

public class DetectCycle {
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

    public static boolean detectCycle(ArrayList<Edge> []graph){
        boolean visited[] = new boolean[graph.length];

        for(int i = 0; i < graph.length; i++){
            if (!visited[i]) {
                if (detectCycleUtil(graph, visited, i, -1)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean detectCycleUtil(ArrayList<Edge> [] graph, boolean visited[], int curr, int par){
        visited[curr] = true;

        for(int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if (!visited[e.dest]) {
                if (detectCycleUtil(graph, visited, e.dest, curr)) {
                    return true;
                }
            }else if(visited[e.dest] && e.dest != par){
                return true;
            }
        }
        return false;
    }

    public static void main(String args[]){
        
        //     (5)
        // 0 ------ 1
        //         / \
        //    (1) /   \ (3)
        //       /     \
        //      2 ----- 3
        //      |  (1)
        //  (2) |
        //      |
        //      4 
        
        @SuppressWarnings("unchecked")
        int v = 5;
        ArrayList<Edge> [] graph = new ArrayList[v];
        
        for(int i = 0; i < v; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 5));

        graph[1].add(new Edge(1, 0, 5));
        graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 3));

        graph[2].add(new Edge(2, 1, 1));
        graph[2].add(new Edge(2, 3, 1));
        graph[2].add(new Edge(2, 4, 2));

        graph[3].add(new Edge(3, 1, 3));
        graph[3].add(new Edge(3, 2, 1));

        graph[4].add(new Edge(4, 2, 2));

        // Neibours of 2

        for(int i = 0; i < graph[2].size(); i++){
            Edge e = graph[2].get(i);
            System.out.println(e.dest);
        }

        System.out.println("Cycle Exists : " + detectCycle(graph));
    }
}
