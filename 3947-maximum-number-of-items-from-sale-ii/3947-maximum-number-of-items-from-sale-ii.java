import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int cheapest = Integer.MAX_VALUE;
        int maxFactor = 0;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            cheapest = Math.min(cheapest, item[1]);
        }

        // mult[f] = count of items whose factor is a multiple of f
        int[] mult = new int[maxFactor + 1];
        for (int[] item : items) {
            mult[item[0]]++;
        }

        for (int f = 1; f <= maxFactor; f++) {
            for (int multiple = 2 * f; multiple <= maxFactor; multiple += f) {
                mult[f] += mult[multiple];
            }
        }

        // Map cost -> total free-item opportunities at that purchase cost
        TreeMap<Long, Long> costToOpportunities = new TreeMap<>();
        long twoCheapest = 2L * cheapest;

        for (int[] item : items) {
            int factor = item[0];
            long cost = item[1];
            long freeOpportunities = mult[factor] - 1L;

            if (freeOpportunities > 0 && cost <= twoCheapest) {
                costToOpportunities.merge(cost, freeOpportunities, Long::sum);
            }
        }

        long remBudget = budget;
        long totalItems = 0;

        // Greedily buy cheapest beneficial pairs first
        for (Map.Entry<Long, Long> entry : costToOpportunities.entrySet()) {
            long cost = entry.getKey();
            long opportunities = entry.getValue();

            long take = Math.min(opportunities, remBudget / cost);
            totalItems += 2L * take; // 'take' purchased copies + 'take' free copies
            remBudget -= take * cost;
        }

        // Spend leftover budget on the cheapest item
        totalItems += remBudget / cheapest;

        return (int) totalItems;
    }
}