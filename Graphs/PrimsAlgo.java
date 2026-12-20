import java.util.*;

public class PrimsAlgo {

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

    public static class Pair{
        int v;
        int w;

        public Pair(int v, int w){
            this.v = v;
            this.w = w;
        }
    }

    public static void primsMST(ArrayList<Edge> graph[], int src){
        boolean visited[] = new boolean[graph.length];
        int finalCost = 0;
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.w, b.w));
        pq.add(new Pair(src, 0));

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();
            int currV = curr.v;
            int currWt = curr.w;
            if (!visited[currV]) {
                visited[currV] = true;
                finalCost += currWt;

                for(int i = 0; i < graph[currV].size(); i++){
                    Edge e = graph[currV].get(i);
                    pq.add(new Pair(e.dest, e.wt));
                }
            }
        }

        System.out.println("Final Cost of Minimun Spaining Tree : " + finalCost);
    }
    public static void main(String args[]){
        int v = 4;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[] = new ArrayList[v];
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 10));
        graph[0].add(new Edge(0, 2, 15));
        graph[0].add(new Edge(0, 3, 30));

        graph[1].add(new Edge(1, 3, 40));
        graph[1].add(new Edge(1, 0, 10));

        graph[2].add(new Edge(2, 3, 50));
        graph[2].add(new Edge(2, 0, 15));

        graph[3].add(new Edge(3, 0, 30));
        graph[3].add(new Edge(3, 1, 40));
        graph[3].add(new Edge(3, 2, 50));

        primsMST(graph, 0);
    }
}
