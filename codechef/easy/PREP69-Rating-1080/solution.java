import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		String firstLine = br.readLine();
		if (firstLine == null) return;
		int t = Integer.parseInt(firstLine.trim());

		while (t-- > 0) {
		    int n = Integer.parseInt(br.readLine().trim());
		    int[] arr = new int[n];
		    
		    int idx = 0;
		    while (idx < n) {
		        st = new StringTokenizer(br.readLine());
		        while (st.hasMoreTokens() && idx < n) {
		            arr[idx++] = Integer.parseInt(st.nextToken());
		        }
		    }

		    // Two-pointer approach to compact unique elements in-place
		    int i = 0;
		    for (int j = 1; j < n; j++) {
		        if (arr[j] != arr[i]) {
		            i++;
		            arr[i] = arr[j];
		        }
		    }

		    int m = i + 1;
		    sb.append(m).append('\n');
		    for (int k = 0; k < m; k++) {
		        sb.append(arr[k]).append(k == m - 1 ? '\n' : ' ');
		    }
		}

		System.out.print(sb.toString());
	}
}