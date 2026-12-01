class Solution {

    static long LIMIT = 2000000001L;

    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);

        long abc = lcm(ab, c);

        long low = 1;
        long high = 2000000000L;

        while (low < high) {

            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c
                    - mid / ab - mid / bc - mid / ac
                    + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    long lcm(long a, long b) {
        if (a >= LIMIT || b >= LIMIT) {
            return LIMIT;
        }

        long g = gcd(a, b);
        long x = a / g;

        if (x > LIMIT / b) {
            return LIMIT;
        }

        return x * b;
    }
}
