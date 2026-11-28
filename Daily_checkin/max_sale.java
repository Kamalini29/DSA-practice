import java.util.Arrays;
import java.util.Comparator;

public class max_sale {

    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            if (item[1] < minPrice) {
                minPrice = item[1];
            }
        }

        
        int[] multiplesSum = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            for (int m = f; m <= n; m += f) {
                multiplesSum[f] += freq[m];
            }
        }

 
        long[][] entries = new long[n][2];
        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            long price = items[i][1];
            int gain = Math.max(0, multiplesSum[factor] - 1);
            entries[i][0] = price;
            entries[i][1] = gain;
        }

        Arrays.sort(entries, Comparator.comparingLong(a -> a[0]));

        long remBudget = budget;
        long totalItems = 0;
 
        long bestTotal = remBudget / minPrice;

        for (long[] entry : entries) {
            long price = entry[0];
            long gain = entry[1];
            if (gain <= 0 || remBudget < price) {
                continue;
            }

            long canBuy = Math.min(gain, remBudget / price);
            remBudget -= canBuy * price;
            
            totalItems += 2L * canBuy;

           
            long candidate = totalItems + (remBudget / minPrice);
            if (candidate > bestTotal) {
                bestTotal = candidate;
            }
        }

        return (int) bestTotal;
    }
}

