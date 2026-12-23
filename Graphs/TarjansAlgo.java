
import java.util.*;

public class TarjansAlgo {

    static int time = 0;

    public static void dfs(
        int curr,
        int par,
        ArrayList<Integer> graph[],
        boolean vis[],
        int disc[],
        int low[],
        boolean ap[],
        ArrayList<String> bridges
    ) {

        vis[curr] = true;

        disc[curr] = low[curr] = ++time;

        int children = 0;

        for (int i = 0; i < graph[curr].size(); i++) {

            int neigh = graph[curr].get(i);

            // Parent ko ignore karo
            if (neigh == par) {
                continue;
            }

            if (!vis[neigh]) {

                children++;

                dfs(neigh, curr, graph, vis,
                    disc, low, ap, bridges);

                // Child ka low update karo
                low[curr] = Math.min(low[curr], low[neigh]);

                // Bridge condition
                if (low[neigh] > disc[curr]) {
                    bridges.add(curr + "-" + neigh);
                }

                // Articulation Point condition
                if (par != -1 && low[neigh] >= disc[curr]) {
                    ap[curr] = true;
                }

            } else {

                // Back edge
                low[curr] = Math.min(low[curr], disc[neigh]);
            }
        }

        // Root special condition
        if (par == -1 && children > 1) {
            ap[curr] = true;
        }
    }

    public static void main(String args[]) {

        int V = 5;
        @SuppressWarnings("unchecked")
        ArrayList<Integer> graph[] = new ArrayList[V];

        for (int i = 0; i < V; i++) {
            graph[i] = new ArrayList<>();
        }

        // Undirected graph
        graph[0].add(1);
        graph[1].add(0);

        graph[1].add(2);
        graph[2].add(1);

        graph[2].add(0);
        graph[0].add(2);

        graph[1].add(3);
        graph[3].add(1);

        graph[3].add(4);
        graph[4].add(3);

        boolean vis[] = new boolean[V];
        int disc[] = new int[V];
        int low[] = new int[V];
        boolean ap[] = new boolean[V];

        ArrayList<String> bridges = new ArrayList<>();

        time = 0;

        // Disconnected graph ke liye bhi kaam karega
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs(i, -1, graph, vis,
                    disc, low, ap, bridges);
            }
        }

        System.out.println("Bridges: " + bridges);

        System.out.print("Articulation Points: ");

        for (int i = 0; i < V; i++) {
            if (ap[i]) {
                System.out.print(i + " ");
            }
        }
    }
}
