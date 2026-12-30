class Solution {
    @FunctionalInterface
    interface IntUnaryOp {
        int apply(int x);
    }

    public static int square(int n) {
        IntUnaryOp sq = x -> x * x;
        return sq.apply(n);
    }
}