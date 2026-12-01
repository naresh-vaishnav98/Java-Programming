import java.util.*;

public class Heap {

    public static class HeapStructure{
        ArrayList<Integer> arr = new ArrayList<>();
        
        public void add(int data){
            arr.add(data);
            int x = arr.size() - 1;
            int par = (x - 1) / 2;
            while (arr.get(x) < arr.get(par)) {
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
                par = (x-1)/2;
            }
        }

        public int peek(){
            return arr.get(0);
        }

        private void heapify(int i){
            int left = (2 * i) + 1;
            int right = (2 * i) + 2;
            int minIdx = i;

            if (left < arr.size() && arr.get(minIdx) > arr.get(left)) {
                minIdx = left;
            }

            if (right < arr.size() && arr.get(minIdx) > arr.get(right)) {
                minIdx = right;
            }

            if (minIdx != i) {
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);

                heapify(minIdx);
            }
        }

        public int remove(){
            int data = arr.get(0);

            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);

            arr.remove(arr.size()-1);

            heapify(0);

            return data;
        }
        
        public boolean isEmpty(){
            return arr.size() == 0;
        }

        public void heapify(ArrayList<Integer> list, int n, int i){
            int maxIdx = i;

            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n && list.get(left) > list.get(maxIdx)) {
                maxIdx = left;
            }

            if (right < n && list.get(right) > list.get(maxIdx)) {
                maxIdx = right;
            }

            if (maxIdx != i) {
                int temp = list.get(i);
                list.set(i, list.get(maxIdx));
                list.set(maxIdx, temp);

                heapify(list, n, maxIdx);
            }
        }

        public void heapSort(ArrayList<Integer> list){
            int n = list.size();

            for(int i = n / 2 - 1; i >= 0; i--){
                heapify(list,n,i);
            }

            for(int i = n - 1; i >= 0; i--){
                int temp = list.get(0);
                list.set(0, list.get(i));
                list.set(i, temp);

                heapify(list, i, 0);
            }
        }
    }

    
    public static void main(String args[]){
        HeapStructure h = new HeapStructure();
        h.add(5);
        h.add(3);
        h.add(1);
        h.add(6);
        h.add(4);

        while (!h.isEmpty()) {
            System.out.println(h.peek());
            h.remove();
        }

        ArrayList<Integer> list = new ArrayList<>();
        
        list.add(4);
        list.add(10);
        list.add(3);
        list.add(5);
        list.add(1);

        System.out.println(list);
        h.heapSort(list);
        System.out.println(list);
    }
}
