
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] freq = new int[n + 1];

        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] count = freq.clone();

        for (int i = 1; i <= n; i++) {
            for (int j = 2 * i; j <= n; j += i) {
                count[i] += freq[j];
            }
        }

        Arrays.sort(items, (a, b) -> 
            Integer.compare(a[1], b[1])
        );

        long ans = 0;
        long remaining = budget;

        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            if ((long) price > 2L * minPrice) {
                break;
            }

            int freeCount = count[factor] - 1;

            long buy = Math.min(
                freeCount,
                remaining / price
            );

            ans += buy * 2;
            remaining -= buy * price;
        }

        ans += remaining / minPrice;

        return (int) ans;
    }
}
