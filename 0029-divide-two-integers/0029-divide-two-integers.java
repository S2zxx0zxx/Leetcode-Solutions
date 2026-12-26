class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
        boolean negative = (dividend < 0) != (divisor < 0);
        int a = dividend > 0 ? -dividend : dividend;
        int b = divisor > 0 ? -divisor : divisor;
        int result = 0;
        while (a <= b) {
            int value = b, multiple = -1;
            while (value >= (Integer.MIN_VALUE >> 1) && a <= value + value) {
                value += value;
                multiple += multiple;
            }
            a -= value;
            result += multiple;
        }
        return negative ? result : -result;
    }
}