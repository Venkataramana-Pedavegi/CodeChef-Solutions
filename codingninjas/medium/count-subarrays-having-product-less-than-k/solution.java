import java.util.ArrayList;

public class Solution {
    public static int countSubarrays(ArrayList<Integer> arr, int k) {
        if (k <= 1) {
            return 0;
        }

        int count = 0;
        int left = 0;
        long product = 1;

        for (int right = 0; right < arr.size(); right++) {
            product *= arr.get(right);

            while (product >= k) {
                product /= arr.get(left);
                left++;
            }

            count += (right - left + 1);
        }

        return count;
    }
}