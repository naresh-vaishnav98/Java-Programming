public class FloodFill {

    public static void helper(int [][] image, int sr, int sc, int color, boolean vis[][], int orgCol){
        if (sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length || vis[sr][sc] || image[sr][sc] != orgCol) {
            return;
        }

        // Mark visited
        vis[sr][sc] = true;

        // Change original color
        image[sr][sc] = color;
        
        //left
        helper(image, sr, sc-1, color, vis, orgCol);
        //right
        helper(image, sr, sc+1, color, vis, orgCol);
        //Up
        helper(image, sr-1, sc, color, vis, orgCol);
        //Down
        helper(image, sr+1, sc, color, vis, orgCol);
    }

    public static int[][] floodFillAlgo(int [][] image, int sr, int sc, int color){
        boolean vis[][] = new boolean[image.length][image[0].length];
        helper(image, sr, sc, color, vis, image[sr][sc]);
        return image;
    }
    public static void main(String args[]){
        int image[][] = {{1,1,1},{1,1,0},{1,0,1}};
        int sr = 1;
        int sc = 1;
        int color = 2;

        int newImage[][] = floodFillAlgo(image, sr, sc, color);

        for(int i = 0; i < newImage.length; i++){
            for(int j = 0; j < newImage[0].length; j++){
                System.out.print(newImage[i][j]+" ");
            }
            System.out.println();
        }
    }
}
