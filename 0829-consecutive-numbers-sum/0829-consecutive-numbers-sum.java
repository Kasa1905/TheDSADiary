class Solution {

    public int consecutiveNumbersSum(int n) {
	    final double eightN = (8d * ((double) n));
        final double maxM = (-1d + Math.sqrt(1d + eightN)) / 2d;
        final int maxTriangularIndex = (int) Math.floor(maxM);
        int ways = 1;
        int triangular = 1;
        for (int m = 2; m <= maxTriangularIndex; ++m) {
            triangular += m;
            final int difference = n - triangular;
            if ((difference % m) == 0) {
                ways++;
            }
        }
        return ways;
    }

}