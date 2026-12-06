import java.util.*;

public class ValidAnagram {

    public static boolean isAnagram(String str1, String str2){
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        for(int i = 0; i < str1.length(); i++){
            if (map1.containsKey(str1.charAt(i))) {
                int val = map1.get(str1.charAt(i));
                map1.put(str1.charAt(i), val+1);
            }else{
                map1.put(str1.charAt(i), 1);
            }
        }

        for(int i = 0; i < str2.length(); i++){
            if (map2.containsKey(str2.charAt(i))) {
                int val = map2.get(str2.charAt(i));
                map2.put(str2.charAt(i), val+1);
            }else{
                map2.put(str2.charAt(i), 1);
            }
        }

        if (map1.equals(map2)) {
            return true;
        }else{
            return false;
        }
    }
    public static void main(String args[]){
        System.out.println(isAnagram("race", "care"));
        System.out.println(isAnagram("heart", "earth"));
        System.out.println(isAnagram("tulip", "lipid"));
    }
}
