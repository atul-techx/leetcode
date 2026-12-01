class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long ab = lcm(la, lb);
        long bc = lcm(lb, lc);
        long ac = lcm(la, lc);
        long abc = lcm(la, bc);

        long low = 1;
        long high = 2_000_000_000L; // Guaranteed result <= 2 * 10^9

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = (mid / la) + (mid / lb) + (mid / lc)
                       - (mid / ab) - (mid / bc) - (mid / ac)
                       + (mid / abc);

            if (count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return (int) low;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}