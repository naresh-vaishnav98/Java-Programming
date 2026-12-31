package SegmentTrees;

public class CreateST {

    public static void buildST(int i, int si, int sj, int arr[], int tree[]){
        if (si == sj) {
            tree[i] = arr[si];
            return ;
        }

        int mid = (si + sj) / 2;

        buildST(2*i+1, si, mid, arr, tree);

        buildST(2*i+2, mid+1, sj, arr, tree);

        tree[i] = tree[2*i+1] + tree[2*i+1];
    }
    public static void main(String args[]){

        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8};

        int n = arr.length;

        int tree[] = new int[4*n];

        buildST(0, 0, n-1, arr, tree);

        System.out.println("Segment Tree:");

        for(int i = 0; i < tree.length; i++){
            System.out.print(tree[i] + " ");
        }
    }
}
