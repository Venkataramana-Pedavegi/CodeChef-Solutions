import java.util.Scanner;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static long findMinSumSubarray(int n, int k, int[] arr) {
        // Write your code here
        long windowSum = 0;
        for(int i =0; i < k; i++){
            windowSum += arr[i];
        }
        long minSum = windowSum;
        for (int i=k; i<n; i++){
            windowSum += arr[i] - arr[i - k];
            if(windowSum < minSum){
                minSum = windowSum;
            }
        }
        return minSum;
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