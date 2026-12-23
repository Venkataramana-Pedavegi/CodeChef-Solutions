import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String S = br.readLine();
        if (S == null) return;
        S = S.trim();
        
        String KStr = br.readLine();
        if (KStr == null) return;
        int K = Integer.parseInt(KStr.trim());
        
        // Remove dashes and convert to uppercase
        StringBuilder cleanStr = new StringBuilder();
        for (int i = 0; i < S.length(); i++) {
            char c = S.charAt(i);
            if (c != '-') {
                cleanStr.append(Character.toUpperCase(c));
            }
        }
        
        int len = cleanStr.length();
        if (len == 0) return;
        
        int firstGroupSize = len % K;
        if (firstGroupSize == 0) {
            firstGroupSize = K;
        }
        
        StringBuilder result = new StringBuilder();
        result.append(cleanStr.substring(0, firstGroupSize));
        for (int i = firstGroupSize; i < len; i += K) {
            result.append("-").append(cleanStr.substring(i, i + K));
        }
        
        System.out.println(result.toString());
    }
}