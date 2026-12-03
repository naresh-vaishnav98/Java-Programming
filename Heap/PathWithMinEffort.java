import java.util.*;

public class PathWithMinEffort {

    static class Cell {
        int row, col, cost;

        Cell(int row, int col, int cost) {
            this.row = row;
            this.col = col;
            this.cost = cost;
        }
    }

    public static int minCost(int grid[][]) {

        int n = grid.length;
        int m = grid[0].length;

        int dist[][] = new int[n][m];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        PriorityQueue<Cell> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.cost, b.cost)
        );

        dist[0][0] = grid[0][0];

        pq.add(new Cell(0, 0, grid[0][0]));

        int directions[][] = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}
        };

        while (!pq.isEmpty()) {

            Cell current = pq.remove();

            int row = current.row;
            int col = current.col;
            int cost = current.cost;

            if (cost != dist[row][col]) {
                continue;
            }

            if (row == n - 1 && col == m - 1) {
                return cost;
            }

            for (int dir[] : directions) {

                int nr = row + dir[0];
                int nc = col + dir[1];

                if (nr >= 0 && nr < n &&
                    nc >= 0 && nc < m) {

                    int newCost = cost + grid[nr][nc];

                    if (newCost < dist[nr][nc]) {

                        dist[nr][nc] = newCost;

                        pq.add(new Cell(nr, nc, newCost));
                    }
                }
            }
        }

        return -1;
    }

    public static void main(String args[]) {

        int grid[][] = {
            {31, 100, 65, 12, 18},
            {10, 13, 47, 157, 6},
            {100, 113, 174, 11, 33},
            {88, 124, 41, 20, 140},
            {99, 32, 111, 41, 20}
        };

        System.out.println(minCost(grid));
    }
}