import java.util.*;
import java.util.LinkedList;

public class CheckCycleUsingBFS {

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

    public static class Pair {
        int node;
        int parent;

        public Pair(int node, int parent) {
            this.node = node;
            this.parent = parent;
        }
    }

    public static boolean checkCycle(ArrayList<Edge> graph[]){
        Queue<Pair> q = new LinkedList<>();
        boolean visited[] = new boolean[graph.length];

        for(int i = 0; i < graph.length; i++){
            if (!visited[i]) {
                if (checkCycleUtil(graph, i, -1, q, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean checkCycleUtil(ArrayList<Edge> graph[], int curr, int par, Queue<Pair> q, boolean visited[]){
        q.add(new Pair(curr, par));
        visited[curr] = true;
        while (!q.isEmpty()) {

            Pair p = q.remove();

            int current = p.node;
            int parent = p.parent;

            // if (!visited[current]) {

            //     visited[current] = true;

                for (int i = 0; i < graph[current].size(); i++) {

                    Edge e = graph[current].get(i);
                    int neighbour = e.dest;

                    if (!visited[neighbour]) {
                        visited[neighbour] = true;
                        q.add(new Pair(neighbour, current));

                    } else if (neighbour != parent) {
                        return true;
                    }
                }
            // }
        }
        return false;
    }
    public static void main(String args[]){
        
        int v = 10;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> [] graph = new ArrayList[v];
        
        for(int i = 0; i < v; i++){
            graph[i] = new ArrayList<>();
        }

        graph[1].add(new Edge(1, 9, 1));
        graph[1].add(new Edge(1, 5, 1));

        graph[2].add(new Edge(2, 4, 1));
        graph[2].add(new Edge(2, 5, 1));

        graph[4].add(new Edge(4, 2, 1));

        graph[5].add(new Edge(5, 2, 1));
        graph[5].add(new Edge(5, 9, 1));
        graph[5].add(new Edge(5, 1, 1));

        graph[9].add(new Edge(9, 1, 1));
        graph[9].add(new Edge(9, 5, 1));

        // Neibours of 5

        // for(int i = 0; i < graph[5].size(); i++){
        //     Edge e = graph[5].get(i);
        //     System.out.println(e.dest);
        // }

        System.out.println(checkCycle(graph));
    }
}
