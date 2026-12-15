import java.util.*;
import java.util.LinkedList;
import java.util.Arrays;

public class BipartiteGraph {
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

    public static boolean checkBipartite(ArrayList<Edge> graph[]){
        Queue<Integer> q = new LinkedList<>();
        int color[] = new int[graph.length];
        Arrays.fill(color, -1);

        for(int i = 0; i < graph.length; i++){
            if (color[i] == -1) {
                q.add(i);
                color[i] = 0;
                while (!q.isEmpty()) {
                    int curr = q.remove();
                    for(int j = 0; j < graph[curr].size(); j++){
                        Edge e = graph[curr].get(j);
                        if (color[e.dest] == -1) {
                            color[e.dest] = color[curr] == 0 ? 1 : 0;
                            q.add(e.dest);
                        }else if (color[e.dest] == color[curr]) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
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
        
        int v = 5;
        @SuppressWarnings("unchecked")
        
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

        System.out.println(checkBipartite(graph));
    }
}
