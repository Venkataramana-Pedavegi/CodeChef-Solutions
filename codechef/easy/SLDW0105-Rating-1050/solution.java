import java.util.Scanner;

public class Main {
    public static long findMinSumSubarray(int n, int k, int[] arr) {
        long current_sum = 0;
        
        // Calculate the sum of the first window of size k
        for (int i = 0; i < k; i++) {
            current_sum += arr[i];
        }
        long min_sum = current_sum;

        // Slide the window across the rest of the array
        for (int i = k; i < n; i++) {
            // Add the new element and remove the first element of the previous window
            current_sum += arr[i] - arr[i - k];
            if (current_sum < min_sum) {
                min_sum = current_sum;
            }
        }
        return min_sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();
        System.out.println(findMinSumSubarray(n, k, arr));
    }
}