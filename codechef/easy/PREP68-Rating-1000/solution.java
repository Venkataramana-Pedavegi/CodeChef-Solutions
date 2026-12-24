public static int hasPairWithDifference(int[] A, int N, int B) {
    java.util.Arrays.sort(A);

    int i = 0;
    int j = 1;
    B = Math.abs(B);

    while (i < N && j < N) {
        int diff = A[j] - A[i];

        if (i != j && diff == B) {
            return 1;
        } else if (diff < B) {
            j++;
        } else {
            i++;
            if (i == j) {
                j++;
            }
        }
    }
    return 0;
}