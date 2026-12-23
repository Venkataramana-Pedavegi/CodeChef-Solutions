import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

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
        
        if (pLen > sLen) {
            System.out.println(S);
            return;
        }
        
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < sLen; i++) {
            stack.append(S.charAt(i));
            if (stack.length() >= pLen) {
                boolean match = true;
                int start = stack.length() - pLen;
                for (int j = 0; j < pLen; j++) {
                    if (stack.charAt(start + j) != P.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    stack.setLength(start);
                }
            }
        }
        
        if (stack.length() == 0) {
            System.out.println("Defeat");
        } else {
            System.out.println(stack.toString());
        }
    }
}