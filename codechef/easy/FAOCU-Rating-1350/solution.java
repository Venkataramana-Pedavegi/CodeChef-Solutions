import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String S = br.readLine();
        if (S == null) return;
        S = S.trim();
        String P = br.readLine();
        if (P == null) return;
        P = P.trim();
        
        int sLen = S.length();
        int pLen = P.length();
        
        if (sLen < pLen) {
            System.out.println(-1);
            return;
        }
        
        int[] pCount = new int[26];
        int[] sCount = new int[26];
        
        for (int i = 0; i < pLen; i++) {
            pCount[P.charAt(i) - 'a']++;
            sCount[S.charAt(i) - 'a']++;
        }
        
        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (pCount[i] == sCount[i]) {
                matches++;
            }
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        if (matches == 26) {
            result.add(0);
        }
        
        for (int i = pLen; i < sLen; i++) {
            int rCode = S.charAt(i) - 'a';
            int lCode = S.charAt(i - pLen) - 'a';
            
            sCount[rCode]++;
            if (sCount[rCode] == pCount[rCode]) {
                matches++;
            } else if (sCount[rCode] - 1 == pCount[rCode]) {
                matches--;
            }
            
            sCount[lCode]--;
            if (sCount[lCode] == pCount[lCode]) {
                matches++;
            } else if (sCount[lCode] + 1 == pCount[lCode]) {
                matches--;
            }
            
            if (matches == 26) {
                result.add(i - pLen + 1);
            }
        }
        
        if (result.isEmpty()) {
            System.out.println(-1);
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < result.size(); i++) {
                sb.append(result.get(i)).append(i == result.size() - 1 ? "" : " ");
            }
            System.out.println(sb.toString());
        }
    }
}