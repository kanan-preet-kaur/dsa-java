import java.util.*;

public class InterleaveHalves {
    public static void main(String[] args) {
        Queue<Integer> original = new java.util.LinkedList<>();
        for (int i = 1; i <= 10; i++) {
            original.add(i);
        }
        System.out.println("Original Queue: " + original);
        interleaveQueue(original);
        System.out.println("Interleaved Queue: " + original);
    }

    /**
     * Interleaves first half and second half elements of an even-sized queue in the
     * original queue itself
     * <p>
     * Time Complexity: O(n)
     * <p>
     * Space Complexity: O(n)
     * 
     * @param original The original queue containing all the elements
     */
    public static void interleaveQueue(Queue<Integer> original) {
        int n = original.size();
        if (n < 2 || n % 2 != 0) {
            return;
        }
        Queue<Integer> first = new java.util.LinkedList<>();

        for (int i = 0; i < n / 2; i++) {
            // remove first half elements and add in the new queue
            first.add(original.remove());
        }

        // Interleave elements from new and original queue in the original queue itself
        while (!first.isEmpty()) {
            // adds 1 element from 1st half(stored in queue 'first') to the rear end of
            // original
            original.add(first.remove());
            // adds 1 element from the original(stores only the second half) to the rear end
            // of the original queue
            original.add(original.remove());
        }
    }
}