import java.util.*;

public class AllPathsFromSrc2Dest {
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

    public static void allPaths(ArrayList<Edge> graph[], int src, int dest, String path){
        if (src == dest) {
            System.out.println(path+dest);
            return ;
        }

        for(int i = 0; i < graph[src].size(); i++){
            Edge e = graph[src].get(i);
            allPaths(graph, e.dest, dest, path+src);
        }
    }
    public static void main(String args[]){
        int v = 6;

        @SuppressWarnings("unchecked")
        ArrayList<Edge> [] graph = new ArrayList[v];
        
        for(int i = 0; i < v; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 3, 1));
        // graph[0].add(new Edge(0, 2, 1));

        // graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 3, 1));

        graph[3].add(new Edge(3, 1, 1));

        graph[4].add(new Edge(4, 0, 1));
        graph[4].add(new Edge(4, 1, 1));

        graph[5].add(new Edge(5, 0, 1));
        graph[5].add(new Edge(5, 2, 1));

        // Neibours of 5

        for(int i = 0; i < graph[5].size(); i++){
            Edge e = graph[5].get(i);
            System.out.println(e.dest);
        }

        allPaths(graph, 5, 1, "");
    }
}
