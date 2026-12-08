class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long a[] = new long[n];
        long b[] = new long[n];
        a[0] = nums[0];
        b[n-1] = nums[n-1];
        for(int i = 1;i<n;i++)
            a[i] = a[i-1] + nums[i];
        for(int i = n-2;i>=0;i--)
            b[i] = b[i+1] + nums[i];
        long dp[] = new long[n];
        for(int i = 0;i<n;i++){
            long left = a[i]/(i+1);
            long right = 0;
            if(i<n-1)
                right = b[i+1]/(n-i-1);
            dp[i] = Math.abs(left-right);
        }
        long min = dp[0];
        int ind = 0;
        for(int i = 1;i<n;i++){
            if(dp[i]<min){
                min = dp[i];
                ind = i;
            }
        }
        return ind;
    }
}