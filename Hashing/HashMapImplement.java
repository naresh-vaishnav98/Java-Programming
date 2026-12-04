import java.util.*;

public class HashMapImplement {
    
    public static class HashMap<K,V>{
        private class Node{
            K key;
            V value;

            Node(K key, V value){
                this.key = key;
                this.value = value;;
            }
        }

        int n;
        int N;
        LinkedList<Node> bucket[];

        @SuppressWarnings ("unchecked")
        public HashMap(){
            this.N = 4;
            this.bucket = new LinkedList[4];

            for(int i = 0; i < bucket.length; i++){
                this.bucket[i] = new LinkedList<>();
            }
        }

        @SuppressWarnings ("unchecked")
        public void rehash(){
            LinkedList<Node> oldBucket[] = bucket;
            bucket = new LinkedList[N*2];
            N = N*2;
            for(int i = 0; i < bucket.length; i++){
                bucket[i] = new LinkedList<>();
            } 

            for(int i = 0; i < oldBucket.length; i++){
                LinkedList<Node> ll = oldBucket[i];
                for(int j = 0; j < ll.size(); j++){
                    Node node = ll.get(i);
                    put(node.key, node.value);
                }
            }
        }

        public int hash(K key){
            int hcode = key.hashCode();
            return Math.abs(hcode) % N;
        }

        public int searchInLL(K key, int bi){
            LinkedList<Node> ll = bucket[bi]; 
            int di = 0;
            for(Node node : ll){
                if (node.key == key) {
                    return di;
                }else{
                    di++;
                }
            }
            return -1;
        }

        public void put(K key, V value){
            int bi = hash(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node node = bucket[bi].get(di);
                node.value = value;
            }else{
                bucket[bi].add(new Node(key, value));
                n++;
            }

            double lambda = (double)n/N;
            if (lambda > 2.0) {
                rehash();
            }
        }

        public boolean conatainsKey(K key){
            int bi = hash(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                return true;
            }else{
                return false;
            }
        }

        public V get(K key){
            int bi = hash(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node node = bucket[bi].get(di);
                return node.value;
            }else{
                return null;
            }
        }

        public V remove(K key){
            int bi = hash(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node node = bucket[bi].remove(di);
                n--;
                return node.value;
            }else{
                return null;
            }
        }

        public ArrayList<K> keySet(){
            ArrayList<K> keys = new ArrayList<>();

            for(int i = 0; i < bucket.length; i++){
                LinkedList<Node> ll = bucket[i];
                for(Node node : ll){
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty(){
            return n == 0;
        }
    }
    public static void main(String args[]){
        // System.out.println("Hello");

        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("India", 150);
        hm.put("Russia", 125);
        hm.put("Ukraine", 100);
        hm.put("Italy", 15);

        ArrayList<String> keys = hm.keySet();
        System.out.println(keys);
        
        System.out.println(hm.remove("Ukraine"));
        System.out.println(hm.get("India"));

    }
}
