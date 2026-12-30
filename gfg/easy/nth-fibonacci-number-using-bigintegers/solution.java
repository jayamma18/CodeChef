import java.math.BigInteger;

class Solution {
    public static BigInteger fib(int n) {
        if (n <= 1) {
            return BigInteger.valueOf(n);
        }

        BigInteger prev2 = BigInteger.ZERO; // F(0)
        BigInteger prev1 = BigInteger.ONE;  // F(1)

        for (int i = 2; i <= n; i++) {
            BigInteger current = prev1.add(prev2);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}