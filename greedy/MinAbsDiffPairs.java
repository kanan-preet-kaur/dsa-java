import java.util.*;

public class MinAbsDiffPairs {
    public static void main(String[] args) {
        int[] A = { 4, 1, 8, 7 };
        int[] B = { 2, 3, 6, 5 };
        System.out.println(findSum(A, B));
    }

    /**
     * Finds the minimum possible sum of absolute differences when every element of
     * one array is paired with exactly one element of the other array. Both arrays
     * are sorted so that the closest values are paired together.
     * <p>
     * Time Complexity: O(n log n)
     * <p>
     * Space Complexity: O(log n)
     * 
     * @param A The first array
     * @param B The second array
     * @return The minimum sum of absolute differences over all the pairs of
     *         elements
     *         of 2 arrays
     */
    public static int findSum(int[] A, int[] B) {
        if (A == null || B == null || A.length != B.length) {
            return -1;
        }
        // The closer the numbers, the smaller the difference, so pair them in sorted
        // order
        Arrays.sort(A);
        Arrays.sort(B);
        int sum = 0;
        for (int i = 0; i < A.length; i++) {
            sum += Math.abs(A[i] - B[i]);
        }
        return sum;
    }
}
