
import java.util.*;
import java.util.LinkedList;

public class AlienDictionary {

    public static String findOrder(String dict[], int n, int k) {

        // Step 1: Create graph
        @SuppressWarnings("unchecked")
        ArrayList<Integer> graph[] = new ArrayList[k];

        for (int i = 0; i < k; i++) {
            graph[i] = new ArrayList<>();
        }

        // Step 2: Compare adjacent words
        for (int i = 0; i < n - 1; i++) {

            String word1 = dict[i];
            String word2 = dict[i + 1];

            int len = Math.min(word1.length(), word2.length());

            boolean different = false;

            for (int j = 0; j < len; j++) {

                if (word1.charAt(j) != word2.charAt(j)) {

                    int u = word1.charAt(j) - 'a';
                    int v = word2.charAt(j) - 'a';

                    graph[u].add(v);

                    different = true;
                    break;
                }
            }

            // Invalid prefix case
            if (!different && word1.length() > word2.length()) {
                return "";
            }
        }

        // Step 3: Calculate indegree
        int indegree[] = new int[k];

        for (int i = 0; i < k; i++) {
            for (int neighbour : graph[i]) {
                indegree[neighbour]++;
            }
        }

        // Step 4: Add zero indegree vertices
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < k; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // Step 5: Topological Sort
        StringBuilder ans = new StringBuilder();

        while (!q.isEmpty()) {

            int curr = q.remove();

            ans.append((char)(curr + 'a'));

            for (int neighbour : graph[curr]) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }

        // Cycle detection
        if (ans.length() != k) {
            return "";
        }

        return ans.toString();
    }

    public static void main(String args[]) {

        int n = 3;
        int k = 3;

        String dict[] = {
            "caa",
            "aaa",
            "aab"
        };

        System.out.println(findOrder(dict, n, k));
    }
}
