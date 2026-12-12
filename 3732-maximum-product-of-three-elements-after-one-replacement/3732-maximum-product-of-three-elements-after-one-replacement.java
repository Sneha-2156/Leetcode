class Solution {
    public long maxProduct(int[] nums) {
        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        long max3 = Long.MIN_VALUE;
        for (int x : nums) {
            if (x < min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }
            if (x > max1) {
                max3 = max2;
                max2 = max1;
                max1 = x;
            } else if (x > max2) {
                max3 = max2;
                max2 = x;
            } else if (x > max3) {
                max3 = x;
            }
        }
        long ans = Long.MIN_VALUE;
        ans = Math.max(ans, min1 * min2 * 100000L);
        ans = Math.max(ans, max1 * max2 * 100000L);
        ans = Math.max(ans, min1 * max1 * -100000L);
        ans = Math.max(ans, max1 * max2 * max3);
        ans = Math.max(ans, min1 * min2 * max1);
        return ans;
    }
}