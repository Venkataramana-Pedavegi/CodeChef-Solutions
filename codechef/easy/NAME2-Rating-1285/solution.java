import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static boolean isSubsequence(String a, String b) {
        int i = 0;
        int j = 0;
        while (i < a.length() && j < b.length()) {
            if (a.charAt(i) == b.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == a.length();
    }

    public static void main(String[] args) throws java.lang.Exception
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        int T = Integer.parseInt(line.trim());

        StringBuilder out = new StringBuilder();
        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String M = st.nextToken();
            String W = st.nextToken();

            if (isSubsequence(M, W) || isSubsequence(W, M)) {
                out.append("YES\n");
            } else {
                out.append("NO\n");
            }
        }
        System.out.print(out.toString());
    }
}