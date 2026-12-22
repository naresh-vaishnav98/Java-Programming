import java.util.ArrayList;

public class CycleByUnionFind {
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

    static int n = 10;
    static int par[] = new int[n];
    static int rank[] = new int[n];

    public static int find(int x){
        if (par[x] == x) {
            return x;
        }
        return find(par[x]);
    }

    public static void union(int a, int b){
        int parA = find(a);
        int parB = find(b);

        if (parA == parB) {
            return;
        }

        if (rank[parA] == rank[parB]) {
            par[parB] = parA;
            rank[parA]++;
        }else if(rank[parA] < rank[parB]){
            par[parA] = parB;
        }else{
            par[parB] = parA;
        }
    }

    public static boolean isCycle(ArrayList<Edge> edges) {

        // Initialize parents
        for (int i = 0; i < n; i++) {
            par[i] = i;
            rank[i] = 0;
        }

        for (Edge e : edges) {

            int parA = find(e.src);
            int parB = find(e.dest);

            if (parA == parB) {
                return true;
            }

            union(e.src, e.dest);
        }

        return false;
    }
    
    public static void main(String args[]){

        ArrayList<Edge> edges = new ArrayList<>();

        edges.add(new Edge(1, 9, 1));
        edges.add(new Edge(1, 5, 1));

        edges.add(new Edge(2, 5, 1));
        edges.add(new Edge(2, 7, 1));
        
        edges.add(new Edge(5, 9, 1));
        edges.add(new Edge(5, 2, 1));
        edges.add(new Edge(5, 1, 1));
        
        edges.add(new Edge(7, 2, 1));
        
        edges.add(new Edge(9, 1, 1));
        edges.add(new Edge(9, 5, 1));

        System.out.println(isCycle(edges));
    }    
}
