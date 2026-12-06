import java.util.*;

public class ItenaryForTickets {

    public static void itineryofTickets(HashMap<String,String> hm){
        Set<String> set = hm.keySet();
        String start = "";
        String result = "";

        for (String key : set) {
            if (key != hm.get(key)) {
                start = key;
            }
        }

        result += start;
        
        for(int i = 0; i < hm.size(); i++){
            result += " -> " + hm.get(start);
            start = hm.get(start);
        }

        System.out.println(result);

    }
    public static void main(String args[]){
        HashMap<String,String> tickets = new HashMap<>();
        tickets.put("Chennai","Bengaluru");
        tickets.put("Mumbai","Delhi");
        tickets.put("Goa","Chennai");
        tickets.put("Delhi","Goa");

        itineryofTickets(tickets);
        
    }
}
