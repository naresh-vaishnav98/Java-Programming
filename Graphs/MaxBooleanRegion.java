public class MaxBooleanRegion {

    public static int maxRegion(int arr[][]){
        int maxR = 0;
        boolean visited[][] = new boolean[arr.length][arr[0].length];
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                if (!visited[i][j] && arr[i][j] == 1) {
                    int reg = dfs(arr, visited, i, j);
                    maxR = Math.max(maxR, reg);
                }
            }
        }
        return maxR;
    }

    public static int dfs(int arr[][], boolean visited[][], int currRow, int currCol){
        int regCount = 1;
        int dir[][] = {{-1, -1}, {-1, 0}, {-1, 1}, { 0, -1}, { 0, 1}, { 1, -1}, { 1, 0},  { 1, 1}};
        visited[currRow][currCol] = true;
        for(int i = 0; i < dir.length; i++){
            int newRow = currRow + dir[i][0];
            int newCol = currCol + dir[i][1];

            if (newRow >= 0 && newRow < arr.length && newCol >= 0 && newCol < arr[0].length && arr[newRow][newCol] == 1 && !visited[newRow][newCol]) {
                regCount+= dfs(arr, visited, newRow, newCol);
            }
        }
        return regCount;
    }
    public static void main(String args[]){
        int arr[][] = { 
            {0, 0, 1, 1, 0}, 
            {0, 0, 1, 1, 0}, 
            {0, 0, 0, 0, 0}, 
            {0, 0, 0, 0, 1} };

        System.out.println(maxRegion(arr));
    }    
}
