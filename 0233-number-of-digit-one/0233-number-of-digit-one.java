class Solution {
    public int countDigitOne(int n) {
        long total = 0;
        for (long p = 1; p <= n; p *= 10)
            total += (n / (p * 10)) * p + Math.min(Math.max(n % (p * 10) - p + 1, 0), p);
        return (int) total;
    }
}