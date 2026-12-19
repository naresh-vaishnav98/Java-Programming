import java.util.*;
import java.util.LinkedList;

public class RottenOranges {

    public static class pair{
        int row;
        int col;

        public pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }

    public static int rottenOrg(int arr[][]){
        Queue<pair> q = new LinkedList<>();
        int freshOranges = 0;
        int time = 0;
        int dir[][] = {{-1,0},{1,0},{0,-1},{0,1}};
        int n = arr.length;
        int m = arr[0].length;

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                if (arr[i][j] == 2) {
                    q.add(new pair(i, j));
                }
                if (arr[i][j] == 1) {
                    freshOranges++;
                }
            }
        }

        while (!q.isEmpty() && freshOranges > 0) {
            int size = q.size();
            for(int i = 0; i < size; i++){
                pair curr = q.remove();
                int r = curr.row;
                int c = curr.col;

                for(int d = 0; d < 4; d++){
                    int newRow = r + dir[d][0];
                    int newCol = c + dir[d][1];
                    if (newRow >= 0 && newRow < n && newCol >= 0 && newCol < m && arr[newRow][newCol] == 1) {
                        arr[newRow][newCol] = 2;
                        freshOranges--;
                        q.add(new pair(newRow, newCol));
                    }
                }
            }
            time++;
        }
        if (freshOranges == 0) {
            return time;
        }
        return freshOranges == 0 ? time : -1;
    }
    public static void main(String args[]){
        // int arr[][] = { {2, 1, 0, 2, 1}, {0, 0, 1, 2, 1}, {1, 0, 0, 2, 1}};

        int arr[][] = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        System.out.println(rottenOrg(arr));
    }
}
