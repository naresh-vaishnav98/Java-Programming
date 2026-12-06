import java.util.*;

public class UnionAndIntersection {

    public static void union(int arr1[], int arr2[]){
        HashSet<Integer> set = new HashSet<>();
        for (int ele : arr1) {
            set.add(ele);
        }

        for (int ele : arr2) {
            set.add(ele);
        }

        System.out.println(set);
    }

    public static void intersection(int arr1[], int arr2[]){
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < arr1.length; i++){
            for(int j = 0; j < arr2.length; j++){
                if (arr1[i] == arr2[j]) {
                    set.add(arr1[i]);
                }
            }
        }

        System.out.println(set);
    }
    public static void main(String args[]){
        int arr1[] = {7, 3, 9};
        int arr2[] = {6, 3, 9, 2, 9, 4};

        union(arr1, arr2);
        intersection(arr1, arr2);
    }
}
