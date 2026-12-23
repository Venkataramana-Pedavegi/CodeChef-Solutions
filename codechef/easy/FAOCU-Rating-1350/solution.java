import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine().trim();
        String p = br.readLine().trim();

        int n = s.length();
        int m = p.length();

        int[] pCount = new int[26];
        int[] sCount = new int[26];

        for (int i = 0; i < m; i++) {
            pCount[p.charAt(i) - 'a']++;
            sCount[s.charAt(i) - 'a']++;
        }

        StringBuilder sb = new StringBuilder();
        if (Arrays.equals(pCount, sCount)) {
            sb.append(0).append(' ');
        }

        for (int i = m; i < n; i++) {
            sCount[s.charAt(i) - 'a']++;
            sCount[s.charAt(i - m) - 'a']--;

            if (Arrays.equals(pCount, sCount)) {
                sb.append(i - m + 1).append(' ');
            }
        }

        if (sb.length() == 0) {
            System.out.println(-1);
        } else {
            System.out.println(sb.toString().trim());
        }
    }
}