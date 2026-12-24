import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.io.IOException;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine().trim());

        while (T-- > 0) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());

            int[] arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < N; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            int sum = 0;

            // Sum of the first K elements (First Window)
            for (int i = 0; i < K; i++) {
                sum += arr[i];
            }

            int max = sum;

            // Sliding Window Technique
            for (int i = K; i < N; i++) {
                // Add the new element entering the window from the right
                sum += arr[i];
                // Remove the old element leaving the window from the left
                sum -= arr[i - K];

                if (sum > max) {
                    max = sum;
                }
            }

            System.out.println(max);
        }
    }
}