import java.util.*;

public class PriorityQ {

    public static class Student implements Comparable<Student>{
        String name;
        int rank;

        public Student(String name, int rank){
            this.name = name;
            this.rank = rank;
        }

        @Override 

        public int compareTo(Student s2){
            return this.rank - s2.rank;
        }

    }
    public static void main(String args[]){
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(5);
        pq.add(2);
        pq.add(4);
        pq.add(3);
        pq.add(1);

        while (!pq.isEmpty()) {
            System.out.println(pq.peek());
            pq.remove();
        }

        // PriorityQueue<Student> stud = new PriorityQueue<>(Comparator.reverseOrder());
        PriorityQueue<Student> stud = new PriorityQueue<>();
        stud.add(new Student("Avi", 5));
        stud.add(new Student("Dinesh", 6));
        stud.add(new Student("Ramesh", 1));
        stud.add(new Student("Mayank", 3));

        while (!stud.isEmpty()) {
            System.out.println(stud.peek().name+" -> "+stud.peek().rank);
            stud.remove();
        }
    }
}
