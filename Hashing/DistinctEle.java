import java.util.*;
// import java.util.stream.Gatherer.Integrator;

public class DistinctEle {

    public static void distincElementList(int arr[]){
        HashSet<Integer> hs = new HashSet<>();
        for (int elem : arr) {
            hs.add(elem);
        }

        System.out.println(hs);
    }
    public static void main(String args[]){
        int arr[] = {4, 3, 2, 5, 6, 7, 3, 4, 2, 1};
        distincElementList(arr);
    }
}
