import java.util.*;

public class Reverse {
    public static void main(String[] args) {
        Queue<Integer> q = new java.util.LinkedList<>();
        for (int i = 1; i <= 10; i++) {
            q.add(i);
        }

        System.out.println("Original Queue: " + q);
        reverseQueue(q);
        System.out.println("Reversed Queue: " + q);
    }

    /**
     * Reverses a Queue in place by using a Stack data structure
     * <p>
     * Time Complexity: O(n)
     * <p>
     * Space Complexity: O(n)
     * 
     * @param q The original queue to be reversed
     */
    public static void reverseQueue(Queue<Integer> q) {
        if (q == null || q.size() < 2) {
            return;
        }
        Stack<Integer> s = new Stack<>();

        //Transfer elements of queue to a stack
        while (!q.isEmpty()) {
            s.push(q.remove());
        }

        // Stack uses LIFO principle
        while (!s.isEmpty()) {
            q.add(s.pop());
        }
    }
}