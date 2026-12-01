class Solution {
    long hcf(long a, long b) {
        if (b == 0) return a;
        return hcf(b, a % b);
    }
    long lcm(long a, long b) {
        return (a / hcf(a, b)) * b;
    }
    long cntMul(long x, long l, long r) {
        return (r / x) - ((l - 1) / x);
    }
    long helper(long a, long b, long c, long l, long r) {
        long mulA = cntMul(a, l, r);
        long mulB = cntMul(b, l, r);
        long mulC = cntMul(c, l, r);
        long lcmAB = lcm(a, b);
        long mulAB = cntMul(lcmAB, l, r);

        long lcmBC = lcm(b, c);
        long mulBC = cntMul(lcmBC, l, r);

        long lcmAC = lcm(a, c);
        long mulAC = cntMul(lcmAC, l, r);

        long lcmABC = lcm(c, lcmAB);
        long mulABC = cntMul(lcmABC, l, r);

        return mulA + mulB + mulC - mulAB - mulBC - mulAC + mulABC;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long l = 1, r = (long) 1e18;
        long n1 = n;
        long res = -1;

        while (l <= r) {
            long mid = l + (r - l) / 2;

            long cnt = helper(a, b, c, 1, mid);

            if (cnt >= n1) {
                res = mid;      
                r = mid - 1;
            } else {
                l = mid + 1;   
            }
        }

        return (int) res;
    }
}