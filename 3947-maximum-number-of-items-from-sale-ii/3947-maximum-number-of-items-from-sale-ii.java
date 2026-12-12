
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxF = 0;
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            maxF = Math.max(maxF, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] cnt = new int[maxF + 1];

        for (int[] item : items) {
            cnt[item[0]]++;
        }

        int[] multiples = new int[maxF + 1];

        for (int f = 1; f <= maxF; f++) {
            for (int j = f; j <= maxF; j += f) {
                multiples[f] += cnt[j];
            }
        }

        long[][] doubles = new long[n][];
        int size = 0;

        for (int[] item : items) {
            int gain = multiples[item[0]] - 1;

            if (gain > 0) {
                doubles[size++] = new long[]{item[1], gain};
            }
        }

        doubles = Arrays.copyOf(doubles, size);

        Arrays.sort(doubles, (a, b) -> Long.compare(a[0], b[0]));

        long remaining = budget;
        long total = 0;

        for (long[] item : doubles) {
            long price = item[0];

            if (price > 2 * minPrice || price > remaining) {
                break;
            }

            long count = Math.min(item[1], remaining / price);

            total += count;
            remaining -= count * price;
        }

        return (int) (2 * total + remaining / minPrice);
    }
}
