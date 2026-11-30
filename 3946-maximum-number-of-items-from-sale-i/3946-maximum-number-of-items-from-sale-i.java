
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] dp = new int[budget + 1];

        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            int price = items[i][1];

            int freeCount = 0;

            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % factor == 0) {
                    freeCount++;
                }
            }

            int[] buy = new int[budget + 1];

            for (int j = price; j <= budget; j++) {
                buy[j] = Math.max(
                    dp[j - price] + freeCount + 1,
                    buy[j - price] + 1
                );
            }

            for (int j = 0; j <= budget; j++) {
                dp[j] = Math.max(dp[j], buy[j]);
            }
        }

        return dp[budget];
    }
}
