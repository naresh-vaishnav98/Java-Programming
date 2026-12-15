import java.util.*;
import java.util.LinkedList;

public class BFS {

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

    public static void createGraph(ArrayList<Edge> graph[]){

        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        graph[6].add(new Edge(6, 5, 1));
    }

    public static void breadthFirst(ArrayList<Edge> graph[]){
        boolean visited[] = new boolean[graph.length];

        for(int i = 0; i < graph.length; i++){
            if (!visited[i]) {
                breadthFirstUtil(graph,visited);
            }
        }
    }

    public static void breadthFirstUtil(ArrayList<Edge> [] graph, boolean visited[]){
        Queue<Integer> q = new LinkedList<>();

        q.add(0);

        while (!q.isEmpty()) {
            int curr = q.remove();
            if (!visited[curr]) {
                visited[curr] = true;
                System.out.print(curr + " ");
                for(int i = 0; i < graph[curr].size(); i++){
                    q.add(graph[curr].get(i).dest);
                }
            }
        }
    }

    public static void depthFirst(ArrayList<Edge> graph[]){
        boolean visited [] = new boolean[graph.length];

        for(int i = 0; i < graph.length; i++){
            if (!visited[i]) {
                depthFirstUtil(graph, i, visited);
            }
        }
    }

    public static void depthFirstUtil(ArrayList<Edge> graph[], int curr, boolean visited[]){
        visited[curr] = true;

        System.out.print(curr + " ");

        for(int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if (!visited[e.dest]) {
                depthFirstUtil(graph, e.dest, visited);
            }
        }
    }

    public static boolean hasPath(int src, int dest, ArrayList<Edge> graph[], boolean visited[]){
        if (src == dest) {
            return true;
        }  
        visited[src] = true;

        for(int i = 0; i < graph[src].size(); i++){
            Edge e = graph[src].get(i);
            if (!visited[e.dest] && hasPath(e.dest, dest, graph, visited)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String args[]){

        int vertex = 7;
        ArrayList<Edge> [] graph = new ArrayList[vertex];

        createGraph(graph);

        System.out.print("Breadth First search : ");
        breadthFirst(graph);

        System.out.println();

        System.out.print("Depth First search : ");
        // boolean visited[] = new boolean[vertex];
        depthFirst(graph);

        System.out.println();
        System.out.println(hasPath(0, 5, graph, new boolean[vertex]));
    }
}
