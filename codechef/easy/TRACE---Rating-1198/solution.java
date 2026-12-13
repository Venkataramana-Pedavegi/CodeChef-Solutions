import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int[][] A = new int[N][N];

            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    A[i][j] = sc.nextInt();
                }
            }

            long ans = Long.MIN_VALUE;

            // Diagonals starting from the first row
            for (int col = 0; col < N; col++) {
                long sum = 0;

                for (int i = 0, j = col; i < N && j < N; i++, j++) {
                    sum = Math.max((long) A[i][j], sum + A[i][j]);
                    ans = Math.max(ans, sum);
                }
            }

            // Diagonals starting from the first column
            for (int row = 1; row < N; row++) {
                long sum = 0;

                for (int i = row, j = 0; i < N && j < N; i++, j++) {
                    sum = Math.max((long) A[i][j], sum + A[i][j]);
                    ans = Math.max(ans, sum);
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
