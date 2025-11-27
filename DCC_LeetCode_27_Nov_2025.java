class Solution {
    public long maxSubarraySum(int[] nums, int k) {
        int n = nums.length;

        long[] minPrefix = new long[k];
        for (int i = 0; i < k; i++) minPrefix[i] = Long.MAX_VALUE;

        long prefix = 0L;        // this will represent P[idx]
        long ans = Long.MIN_VALUE;

        // P[0] = 0 has remainder 0
        minPrefix[0] = 0L;

        // iterate idx from 1..n corresponding to P[1]..P[n]
        for (int idx = 1; idx <= n; idx++) {
            prefix += nums[idx - 1];      // now prefix == P[idx]
            int rem = idx % k;            // use prefix index remainder
 
            if (minPrefix[rem] != Long.MAX_VALUE) {
                ans = Math.max(ans, prefix - minPrefix[rem]);
            }

            // update smallest prefix seen for this remainder
            minPrefix[rem] = Math.min(minPrefix[rem], prefix);
        }

        
        return ans;
    }
}
