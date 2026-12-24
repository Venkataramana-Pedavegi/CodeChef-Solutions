import java.util.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());
        
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            
            Set<Integer> setA = new HashSet<>();
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                setA.add(Integer.parseInt(st.nextToken()));
            }
            
            int commonCount = 0;
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                if (setA.contains(Integer.parseInt(st.nextToken()))) {
                    commonCount++;
                }
            }
            
            System.out.println(commonCount);
        }
    }
}