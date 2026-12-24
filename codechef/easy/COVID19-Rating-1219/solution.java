import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {

    public static void solve(int testId, Scanner sc) {
        int n = sc.nextInt();
        ArrayList<Integer> v = new ArrayList<>();

        for (int i = 1; i <= n; ++i) {
            int x = sc.nextInt();
            v.add(x);
        }

        int mn = n;
        int mx = 0;
        int l = 0;

        // Using a sliding window approach to find connected components
        for (int i = 0; i < v.size(); ++i) {
            // If the distance between current and previous person is > 2, start a new window
            if (i > 0 && v.get(i) - v.get(i - 1) > 2) {
                l = i;
            }
            // If we reach the end of the array or the next person is too far, evaluate the window size
            if (i + 1 == v.size() || v.get(i + 1) - v.get(i) > 2) {
                int cur = i - l + 1;
                if (cur < mn) mn = cur;
                if (cur > mx) mx = cur;
            }
        }

        System.out.println(mn + " " + mx);
    }

    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int tests = sc.nextInt();
            for (int i = 1; i <= tests; ++i) {
                solve(i, sc);
            }
        }
        sc.close();
    }
}