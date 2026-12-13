public class IndianCoins {
    public static void main(String[] args) {
        int[] coins = { 1, 2, 5, 10, 20, 50, 100, 500, 2000 };
        int amount = 590;

        System.out.println("No. of coins: " + countIndianCoins(coins, amount));
    }

    /**
     * Calculates the minimum number of coins/notes required to pay the amount using greedy approach
     * <p>
     * Time complexity: O(n + k)
     * <p>
     * Space Complexity: O(1)
     * 
     * @param coins  The denominations available sorted in ascending order
     * @param amount The amount to be paid
     * @return The minimum number of coins/notes
     */
    public static int countIndianCoins(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }
        int count = 0;

        for (int i = coins.length - 1; i >= 0; i--) {
            while (coins[i] <= amount) {
                count++;
                amount -= coins[i];
            }
        }

        return count;
    }
}