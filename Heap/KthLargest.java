import java.util.*;

public class KthLargest {

    public static void kthLargestElement(int stream[], int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int num : stream){
            if (pq.size() < k) {
                pq.add(num);
            }else if(num > pq.peek()){
                pq.remove();
                pq.add(num);
            }

            if (pq.size() < k) {
                System.out.print("_ ");
            }else{
                System.out.print(pq.peek() + " ");
            }
        }
    } 
    public static void main(String args[]){
        
        int stream[] = {10, 20, 11, 70, 50, 40, 100, 5};

        kthLargestElement(stream,3);
    }
}
