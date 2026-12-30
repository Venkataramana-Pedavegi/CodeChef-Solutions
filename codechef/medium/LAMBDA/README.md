# LAMBDA

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lambda function

You are given an array of integers and a specified transformation operation. Your task is to apply the given operation to every element in the array and output the resulting array. The supported transformation operations are:

- DOUBLE: Multiply the number by $2$.
- SQUARE: Square the number ($x \times x$).
- NEGATE: Multiply the number by $-1$.
- INCREMENT: Add $1$ to the number.

 **Task** Complete the following methods:

-

`getOperation()`

- Return a **lambda expression** for each transformation.
-

`transformArray()`

- Apply the provided `LongUnaryOperator` to every array element using `applyAsLong()`.
- Return the transformed array.

You must use **lambda expressions** to define all four transformations.

### Input Format
- The first line contains an integer $T$, the number of test cases.
- For each test case, the input consists of:
- An integer $N$, representing the number of elements in the array.
- A string $\text{OPERATION}$, representing the transformation to apply (`DOUBLE`, `SQUARE`, `NEGATE`, or `INCREMENT`).
- $N$ space-separated integers $A_1, A_2, \dots, A_N$, representing the elements of the array.
### Output Format

For every test case, print the transformed array on one line.

### Sample 1:
Input
Output
```
2
5 DOUBLE
1 -2 0 3 4
4 SQUARE
-2 3 0 5
```
```
2 -4 0 6 8
4 9 0 25
```

## Solution

**Language:** Java  
**Runtime:** 0.29 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T10:40:24.105Z  

```java
import java.io.*;
import java.util.*;
import java.util.function.LongUnaryOperator;

class Codechef
{
    static LongUnaryOperator getOperation(String operation)
    {
        switch (operation)
        {
            case "DOUBLE":
                return x -> x * 2;

            case "SQUARE":
                return x -> x * x;

            case "NEGATE":
                return x -> -x;

            case "INCREMENT":
                return x -> x + 1;

            default:
                throw new IllegalArgumentException(
                    "Invalid operation:"
                + operation);
        }
    }

    static long[] transformArray(
        long[] arr,
        LongUnaryOperator operation )
    {
        long[] result = new long[arr.length];

        for (int i = 0; i < arr.length; i++)
        {
            result[i] =
                operation.applyAsLong(arr[i]);
        }

        return result;
    }

    public static void main(String[] args)
        throws Exception
    {
        BufferedReader br =
            new BufferedReader(
                new InputStreamReader(System.in)
            );

        int t = Integer.parseInt(br.readLine());

        while (t-- > 0)
        {
            StringTokenizer st =
                new StringTokenizer(br.readLine());

            int n =
                Integer.parseInt(st.nextToken());

            String operationName =
                st.nextToken();

            long[] arr = new long[n];

            st =
                new StringTokenizer(br.readLine());

            for (int i = 0; i < n; i++)
            {
                arr[i] =
                    Long.parseLong(st.nextToken());
            }

            LongUnaryOperator operation =
                getOperation(operationName);

            long[] result =
                transformArray(arr, operation);

            for (int i = 0; i < n; i++)
            {
                if (i > 0)
                {
                    System.out.print(" ");
                }

                System.out.print(result[i]);
            }

            System.out.println();
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/LAMBDA)