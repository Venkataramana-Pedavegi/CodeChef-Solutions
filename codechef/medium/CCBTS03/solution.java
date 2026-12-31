import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder out = new StringBuilder();
		String line =br.readLine();
		if(line == null) return;
		int T = Integer.parseInt(line.trim());
		while(T-- > 0) {
		    StringTokenizer st =new StringTokenizer(br.readLine());
		    int N = Integer.parseInt(st.nextToken());
		    int K = Integer.parseInt(st.nextToken());
		    long[] s = new long[N];
		    st = new StringTokenizer(br.readLine());
		    for(int i = 0; i<N; i++){
		        while(!st.hasMoreTokens()){
		            st = new StringTokenizer(br.readLine());
		        }
		        s[i] = Long.parseLong(st.nextToken());
		    }
		    if(K == 1){
		        out.append(0).append('\n');
		        continue;
		    }
		    Arrays.sort(s);
		    long minDiff = Long.MAX_VALUE;
		    for(int i=0; i<=N-K; i++){
		        long diff = s[i+ K -1] - s[i];
		        if(diff < minDiff){
		            minDiff = diff;
		        }
		    }
		    out.append(minDiff).append('\n');
		    
		}
		System.out.print(out.toString());

	}
}
