import java.util.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            long[] a = new long[n];
            long[] b = new long[n];
            
            String[] lineA = br.readLine().trim().split("\\s+");
            for (int i = 0; i < n; i++) {
                a[i] = Long.parseLong(lineA[i]);
            }
            
            String[] lineB = br.readLine().trim().split("\\s+");
            for (int i = 0; i < n; i++) {
                b[i] = Long.parseLong(lineB[i]);
            }
            
            long[] c = new long[2 * n];
            System.arraycopy(a, 0, c, 0, n);
            System.arraycopy(b, 0, c, n, n);
            
            Arrays.sort(c);
            
            long result = Long.MAX_VALUE;
            for (int i = n - 1; i < 2 * n; i++) {
                result = Math.min(result, c[i] - c[i - n + 1]);
            }
            
            sb.append(result).append("\n");
        }
        
        System.out.print(sb);
    }
}