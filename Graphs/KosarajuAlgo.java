
import java.util.*;

public class KosarajuAlgo {

    public static void dfs1(
        ArrayList<Integer> graph[],
        int curr,
        boolean vis[],
        Stack<Integer> stack
    ) {

        vis[curr] = true;

        for (int neighbour : graph[curr]) {
            if (!vis[neighbour]) {
                dfs1(graph, neighbour, vis, stack);
            }
        }

        // Push after visiting all neighbours
        stack.push(curr);
    }

    public static void dfs2(
        ArrayList<Integer> reverseGraph[],
        int curr,
        boolean vis[]
    ) {

        vis[curr] = true;

        System.out.print(curr + " ");

        for (int neighbour : reverseGraph[curr]) {
            if (!vis[neighbour]) {
                dfs2(reverseGraph, neighbour, vis);
            }
        }
    }

    public static void kosaraju(
        ArrayList<Integer> graph[],
        int V
    ) {

        // Step 1: DFS and fill stack
        boolean vis[] = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs1(graph, i, vis, stack);
            }
        }

        // Step 2: Reverse the graph
        @SuppressWarnings("unchecked")
        ArrayList<Integer> reverseGraph[] = new ArrayList[V];

        for (int i = 0; i < V; i++) {
            reverseGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < V; i++) {
            for (int neighbour : graph[i]) {

                reverseGraph[neighbour].add(i);
            }
        }

        // Step 3: DFS on reversed graph
        java.util.Arrays.fill(vis, false);
        

        int count = 0;

        while (!stack.isEmpty()) {

            int curr = stack.pop();

            if (!vis[curr]) {

                count++;

                System.out.print("SCC " + count + ": ");

                dfs2(reverseGraph, curr, vis);

                System.out.println();
            }
        }

        System.out.println("Total SCC: " + count);
    }

    public static void main(String args[]) {

        int V = 5;
        @SuppressWarnings("unchecked")
        ArrayList<Integer> graph[] = new ArrayList[V];

        for (int i = 0; i < V; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(1);
        graph[1].add(2);
        graph[2].add(0);
        graph[2].add(3);
        graph[3].add(4);
        graph[4].add(3);

        kosaraju(graph, V);
    }
}
