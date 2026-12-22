
import java.util.*;
import java.util.LinkedList;

public class TaskSchedule {

    public static boolean canFinish(
            int n, int prerequisites[][]) {

        // Create graph
        @SuppressWarnings("unchecked")
        ArrayList<Integer> graph[] = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Calculate indegree
        int indegree[] = new int[n];

        for (int i = 0; i < prerequisites.length; i++) {

            int task = prerequisites[i][0];
            int pre = prerequisites[i][1];

            graph[pre].add(task);

            indegree[task]++;
        }

        // Add zero indegree vertices
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {

            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // BFS
        int count = 0;

        while (!q.isEmpty()) {

            int curr = q.remove();

            count++;

            for (int i = 0; i < graph[curr].size(); i++) {

                int neighbour = graph[curr].get(i);

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }

        return count == n;
    }

    public static void main(String args[]) {

        int n = 4;

        int prerequisites[][] = {
            {1, 0},
            {2, 0},
            {3, 1},
            {3, 2}
        };

        System.out.println(canFinish(n, prerequisites));
    }
}
