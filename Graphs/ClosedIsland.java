
public class ClosedIsland {

    public static void dfs(int mat[][], int i, int j) {

        int n = mat.length;
        int m = mat[0].length;

        if (i < 0 || j < 0 || i >= n || j >= m ||
            mat[i][j] == 0) {
            return;
        }

        mat[i][j] = 0;

        // Left
        dfs(mat, i, j - 1);

        // Right
        dfs(mat, i, j + 1);

        // Up
        dfs(mat, i - 1, j);

        // Down
        dfs(mat, i + 1, j);
    }

    public static int closedIsland(int mat[][]) {

        int n = mat.length;
        int m = mat[0].length;

        // Step 1: First and last column
        for (int i = 0; i < n; i++) {
            if (mat[i][0] == 1) {
                dfs(mat, i, 0);
            }

            if (mat[i][m - 1] == 1) {
                dfs(mat, i, m - 1);
            }
        }

        // Step 2: First and last row
        for (int j = 0; j < m; j++) {
            if (mat[0][j] == 1) {
                dfs(mat, 0, j);
            }

            if (mat[n - 1][j] == 1) {
                dfs(mat, n - 1, j);
            }
        }

        // Step 3: Count remaining islands
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (mat[i][j] == 1) {
                    count++;

                    dfs(mat, i, j);
                }
            }
        }

        return count;
    }

    public static void main(String args[]) {

        int mat[][] = {
            {0, 0, 0, 0, 0},
            {0, 1, 1, 0, 0},
            {0, 1, 0, 1, 0},
            {0, 0, 0, 1, 0},
            {0, 0, 0, 0, 0}
        };

        System.out.println(closedIsland(mat));
    }
}
