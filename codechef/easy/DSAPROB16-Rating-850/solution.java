import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int even = 0;

        while (even < n) {
            while (even < n && arr[even] % 2 != 0) {
                even++;
            }

            if (even == n) {
                break;
            }
            int odd = even + 1;

            while (odd < n && arr[odd] % 2 == 0) {
                odd++;
            }

            if (odd == n) {
                break;
            }
            int temp = arr[odd];
            for (int j = odd; j > even; j--) {
                arr[j] = arr[j - 1];
            }

            arr[even] = temp;

            even++;
        }
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}