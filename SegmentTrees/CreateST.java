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

        tree[i] = tree[2*i+1] + tree[2*i+2];
    }

    public static int getSum(int i, int si, int sj, int qi,  int qj, int tree[]){
        if (qj < si || qi > sj) {
            return 0;
        }

        if (qi <= si && sj <= qj) {
            return tree[i];
        }

        int mid = (si + sj) / 2;
        int leftSum = getSum(2*i+1, si, mid, qi, qj, tree);
        int rightSum = getSum(2*i+2, mid+1, sj, qi, qj, tree);

        return leftSum + rightSum;
    }

    public static void updateSum(int i, int si, int sj, int idx, int newVal, int arr[], int tree[]){
        if (si == sj) {
            arr[idx] = newVal;
            tree[i] = newVal;
            return;
        }

        int mid = (si + sj) / 2;

        if (idx <= mid) {
            updateSum(2*i+1, si, mid, idx, newVal, arr, tree);
        }else{
            updateSum(2*i+2, mid+1, sj, idx, newVal, arr, tree);
        }

        tree[i] = tree[2*i+1] + tree[2*i+2];
    }

    public static void buildMaxST(int i, int si, int sj, int arr[], int tree[]){
        if (si == sj) {
            tree[i] = arr[si];
            return ;
        }

        int mid = (si + sj) / 2;

        buildMaxST(2*i+1, si, mid, arr, tree);

        buildMaxST(2*i+2, mid+1, sj, arr, tree);

        tree[i] = Math.max(tree[2*i+1], tree[2*i+2]);
    }

    public static void buildMinST(int i, int si, int sj, int arr[], int tree[]){
        if (si == sj) {
            tree[i] = arr[si];
            return ;
        }

        int mid = (si + sj) / 2;

        buildMinST(2*i+1, si, mid, arr, tree);

        buildMinST(2*i+2, mid+1, sj, arr, tree);

        tree[i] = Math.min(tree[2*i+1], tree[2*i+2]);
    }
    public static void main(String args[]){

        int arr[] = {2, 5, 1, 8, 3, 9, 4, 7};

        int n = arr.length;
        // int tree[] = new int[4*n];
        int sumTree[] = new int[4*n];
        int maxTree[] = new int[4*n];
        int minTree[] = new int[4*n];

        buildST(0, 0, n-1, arr, sumTree);

        // System.out.println("Segment Tree:");

        // for(int i = 0; i < tree.length; i++){
        //     System.out.print(tree[i] + " ");
        // }

        int ans = getSum(0, 0, n-1, 2, 5, sumTree);
        System.out.println(ans);


        // updateSum(0, 0, n-1, 2, 20, arr, sumTree);
        // int ans1 = getSum(0, 0, n-1, 2, 5, sumTree);
        // System.out.println(ans1);


        buildMaxST(0, 0, n-1, arr, maxTree);
        System.out.println("Max Segment Tree:");
        for(int i = 0; i < 2*n-1; i++){
            System.out.print(maxTree[i] + " ");
        }


        buildMinST(0, 0, n-1, arr, minTree);
        System.out.println("Min Segment Tree:");
        for(int i = 0; i < 2*n-1; i++){
            System.out.print(minTree[i] + " ");
        }
    }
}
