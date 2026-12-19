import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }
        String s = sc.next();
        int n = s.length();

        boolean[] visited = new boolean[256];
        int totalDistinct = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (!visited[c]) {
                visited[c] = true;
                totalDistinct++;
            }
        }

        int[] freq = new int[256];
        int left = 0;
        int count = 0;
        int minLen = n + 1;
        int startIdx = 0;

        for (int right = 0; right < n; right++) {
            char rightChar = s.charAt(right);
            freq[rightChar]++;
            if (freq[rightChar] == 1) {
                count++;
            }

            while (count == totalDistinct) {
                int windowLen = right - left + 1;
                if (windowLen < minLen) {
                    minLen = windowLen;
                    startIdx = left;
                }

                char leftChar = s.charAt(left);
                freq[leftChar]--;
                if (freq[leftChar] == 0) {
                    count--;
                }
                left++;
            }
        }

        System.out.println(s.substring(startIdx, startIdx + minLen));
    }
}