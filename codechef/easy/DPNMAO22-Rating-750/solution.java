import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static boolean isVowel(char c) {
        return c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int consonantCount = 0;
        
        for (char ch : s.toCharArray()) {
            if (!isVowel(ch)) {
                consonantCount++;
            }
        }
        System.out.println(factorial(consonantCount));
        sc.close();
    }
}