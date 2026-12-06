import java.util.*;

public class MajorityElement {

    public static ArrayList<Integer> majorityElement(int nums[], ArrayList<Integer> ans){
        
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            if (map.containsKey(num)) {
                int val = map.get(num);
                val++;
                map.put(num, val);
            }else{
                map.put(num, 1);
            }
        }
        Set<Integer> keys = map.keySet();
        for(int key : keys){
            if (map.get(key) > nums.length/3) {
                ans.add(key);
            }
        }
        return ans;
    }
    public static void main(String args[]){
        // int nums[] = {1, 3, 2, 5, 1, 3, 1, 5, 1};
        int nums[] = {1,2};
        ArrayList<Integer> ans = new ArrayList<>();
        
        System.out.println(majorityElement(nums,ans));
    }
}
