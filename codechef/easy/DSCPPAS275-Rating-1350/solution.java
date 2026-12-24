import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static long countSubarrays(long[] arr) {
        long n = arr.length;
        Map<Long, Long> countMap = new HashMap<>();
        long i = 0, j = 0;
        long count = 0;

        while (j < n) {
            countMap.put(arr[(int)j], countMap.getOrDefault(arr[(int)j], 0L) + 1);

            while (countMap.size() == 3) {
                count += (n - j);
                countMap.put(arr[(int)i], countMap.get(arr[(int)i]) - 1);
                if (countMap.get(arr[(int)i]) == 0) {
                    countMap.remove(arr[(int)i]);
                }
                i++;
            }
            j++;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();

        long[] arr = new long[(int)n];
        for (long i = 0; i < n; i++) {
            arr[(int)i] = scanner.nextLong();
        }

        System.out.println(countSubarrays(arr));

        scanner.close();
    }
}