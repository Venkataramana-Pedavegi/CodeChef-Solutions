import java.util.HashMap;
import java.util.Map;

public class Solution {
    public static int findMaxFruits(int[] arr, int n) {
        Map<Integer, Integer> basket = new HashMap<>();
        int left = 0;
        int maxFruits = 0;

        for (int right = 0; right < n; right++) {
            int fruit = arr[right];
            basket.put(fruit, basket.getOrDefault(fruit, 0) + 1);

            while (basket.size() > 2) {
                int leftFruit = arr[left];
                int count = basket.get(leftFruit) - 1;
                if (count == 0) {
                    basket.remove(leftFruit);
                } else {
                    basket.put(leftFruit, count);
                }
                left++;
            }

            maxFruits = Math.max(maxFruits, right - left + 1);
        }

        return maxFruits;
    }
}