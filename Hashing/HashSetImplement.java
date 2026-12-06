import java.util.*;

public class HashSetImplement {
    public static void main(String args[]){
        HashSet<String> hs = new HashSet<>();

        hs.add("Jodhpur");
        hs.add("Jaisalmer");
        hs.add("Jaipur");
        hs.add("Udaipur");
        hs.add("Barmer");

        System.out.println(hs);
        // hs.remove("Jaipur");
        // System.out.println(hs);
        // System.out.println(hs.contains("Jodhpur"));

        // Iterator it = hs.iterator();
        // while (it.hasNext()) {
        //     System.out.println(it.next());
        // }

        // for(String city : hs){
        //     System.err.println(city);
        // }

        LinkedHashSet<String> lhs = new LinkedHashSet<>();
        lhs.add("Delhi");
        lhs.add("Mumbai");
        lhs.add("Noida");
        lhs.add("Banglore");
        lhs.add("Ahmedabad");

        System.out.println(lhs);
        // lhs.remove("Delhi");
        // System.out.println(lhs);

        TreeSet<String> ts = new TreeSet<>();
        ts.add("Delhi");
        ts.add("Mumbai");
        ts.add("Noida");
        ts.add("Banglore");
        ts.add("Ahmedabad");

        System.out.println(ts);
    }
}
