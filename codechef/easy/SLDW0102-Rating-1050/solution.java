import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int K = sc.nextInt();

        long[] arr = new long[N];

        for (int i = 0; i < N; i++)
        {
            arr[i] = sc.nextLong();
        }

        // First window
        long sum = 0;

        for (int i = 0; i < K; i++)
        {
            sum = sum + arr[i];
        }

        long max = sum;

        // Sliding window
        for (int i = K; i < N; i++)
        {
            sum = sum + arr[i] - arr[i - K];

            if (sum > max)
            {
                max = sum;
            }
        }

        System.out.println(max);

        sc.close();
    }
}