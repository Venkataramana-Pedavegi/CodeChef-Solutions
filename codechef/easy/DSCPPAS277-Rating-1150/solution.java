import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        boolean hasZero = false;
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] == 0) {
                hasZero = true;
            }
        }
        
        if (!hasZero) {
            System.out.println(n - 1);
            sc.close();
            return;
        }
        
        int maxLen = 0;
        int prevOnes = 0;
        int currZeros = 0;
        int currOnes = 0;
        
        for (int i = 0; i < n; i++) {
            if (arr[i] == 1) {
                currOnes++;
            } else {
                if (i > 0 && arr[i - 1] == 1) {
                    prevOnes = currOnes;
                    currOnes = 0;
                    currZeros = 1;
                } else {
                    currZeros++;
                }
            }
            maxLen = Math.max(maxLen, prevOnes + currZeros + currOnes);
        }
        
        System.out.println(maxLen);
        sc.close();
    }
}