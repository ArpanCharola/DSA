// Memoized Recursion (Top-Down DP)
// TC: O(n)
// SC: O(n)
// need to understand this properly

import java.util.Arrays;

public class fib3 {
    private static long[] memo;

    public static void main(String[] args) {
        int n = 7;
        memo = new long[n + 1];
        Arrays.fill(memo, -1);   // -1 = "not computed yet"

        System.out.println(fibonacci(n));
    }

    private static long fibonacci(int n) {
        if (n <= 1) return n;

        if (memo[n] != -1) return memo[n];   // already computed? reuse it

        memo[n] = fibonacci(n - 1) + fibonacci(n - 2);
        return memo[n];
    }
}