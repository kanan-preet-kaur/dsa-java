import java.util.*;

public class FractionalKnapsack {
    public static void main(String[] args) {
        int[] value = { 60, 100, 120 };
        int[] weight = { 10, 20, 30 };
        int capacity = 50;

        double maxValue = findMaxValue(value, weight, capacity);
        System.out.println("Max value: " + maxValue);
    }

    /**
     * Solves the Fractional Knapsack problem using a greedy approach: items are
     * taken in descending order of value-to-weight ratio, and the last item is
     * split if it does not fully fit.
     * <p>
     * Time Complexity: O(n log n)
     * <p>
     * Space Complexity: O(n)
     * 
     * @param value    The value of each item
     * @param weight   The weight of each item
     * @param capacity The total capacity of the knapsack
     * @return The maximum value that can be gained
     */
    public static double findMaxValue(int[] value, int[] weight, int capacity) {
        double[][] ratio = new double[value.length][2];
        for (int i = 0; i < value.length; i++) {
            // 0th col -> index; 1st col -> ratio
            ratio[i][0] = i;
            ratio[i][1] = (double) value[i] / weight[i]; // computes value to weight ratio (we need max value and min
                                                         // weight)
        }

        // sort on the basis of ratio in ascending order
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        // Calculating final Value
        double finalVal = 0;
        int cap = capacity;
        for (int i = value.length - 1; i >= 0; i--) {
            int idx = (int) ratio[i][0];
            if (weight[idx] <= cap) {
                finalVal += value[idx];
                cap -= weight[idx];
            } else {
                finalVal += ratio[i][1] * cap;
                cap = 0;
                break;
            }
        }
        return finalVal;
    }
}