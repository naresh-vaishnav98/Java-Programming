import java.util.*;

public class KruskalsAlgo {
    public static class Edge implements Comparable<Edge>{
        int src;
        int dest;
        int wt;

        public Edge(int src, int dest, int wt){
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }

        @Override
        public int compareTo(Edge e2){
            return this.wt - e2.wt;
        }
    }

    static void createGraph(ArrayList<Edge> edges){
        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 15));
        edges.add(new Edge(0, 3, 30));
        edges.add(new Edge(1, 3, 40));
        edges.add(new Edge(2, 3, 50));
    }

    static int n = 4;
    static int par[] = new int[n];
    static int rank[] = new int[n];

    public static void init(){
        for(int i = 0; i < n; i++){
            par[i] = i;
        }
    }

    public static int find(int x){
        if (par[x] == x) {
            return x;
        }

        return par[x] = find(par[x]);
    }

    public static void union(int a, int b){
        int parA = find(a);
        int parB = find(b);

        if (rank[parA] == rank[parB]) {
            rank[parB] = parA;
            rank[parA]++;
        }else if(rank[parA] < rank[parB]){
            rank[parA] = parB;
        }else{
            rank[parB] = parA;
        }
    }

    public static void kruskalsMST(ArrayList<Edge> edges, int v){
        init();
        Collections.sort(edges);
        int ans = 0;
        int count = 0;

        for(int i = 0; count < v-1; i++){
            Edge e = edges.get(i);

            int parA = find(e.src);
            int parB = find(e.dest);

            if (parA != parB) {
                union(e.src, e.dest);
                ans += e.wt;
                count++;
            }
        }
        System.out.println(ans);
    }


    public static void main(String args[]){
        int v = 4;
        ArrayList<Edge> edges = new ArrayList<>();
        createGraph(edges);
        kruskalsMST(edges, v);
    }
}
