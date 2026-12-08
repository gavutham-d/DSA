class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;
        long[] pre = new long[n-1];
        pre[0] = nums[0];
        for(int i=1;i<n-1;i++)
            pre[i] = pre[i-1] + nums[i];
        long[] suff = new long[n-1];
        suff[n-2] = nums[n-1];
        for(int i=n-3;i>=0;i--)
            suff[i] = suff[i+1]+nums[i+1];
        long c = 0;
        for(int i=0;i<n-1;i++)
            if(pre[i]>=suff[i]) c++;
        return (int)c;
    }
}