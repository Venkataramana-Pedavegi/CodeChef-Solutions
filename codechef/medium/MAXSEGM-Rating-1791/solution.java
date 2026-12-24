import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());

        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            
            int[] C = new int[n];
            long[] W = new long[n];

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                C[i] = Integer.parseInt(st.nextToken());
            }

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                W[i] = Long.parseLong(st.nextToken());
            }

            boolean[] visited = new boolean[n];
            long maxSum = 0;
            long currentSum = 0;
            int l = 0;

            for (int r = 0; r < n; r++) {
                while (visited[C[r]]) {
                    visited[C[l]] = false;
                    currentSum -= W[l];
                    l++;
                }

                visited[C[r]] = true;
                currentSum += W[r];

                maxSum = Math.max(maxSum, currentSum);
            }

            out.append(maxSum).append("\n");
        }
        System.out.print(out);
    }
}