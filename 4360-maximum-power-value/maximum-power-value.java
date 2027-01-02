class Solution {
    public int maximumPowerValue(int n) {

        if (n == 1) return 1;

        int temp = 1;
        double maxPow = Double.NEGATIVE_INFINITY;

        for (int i = 1; i < n; i++) {

            double curr = (n - i) * Math.log(i);

            if (curr > maxPow) {
                maxPow = curr;
                temp = i;
            }
        }

        long m = 1000000007L;
        long r = 1;

        long aa = temp;
        int b = n - temp;

        while (b > 0) {

            if ((b & 1) == 1) {
                r = (r * aa) % m;
            }

            aa = (aa * aa) % m;
            b >>= 1;
        }

        return (int) r;
    }
}