class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pre = new long[n];
        pre[0] = nums[0];
        for(int i=1;i<n;i++)
            pre[i] = pre[i-1] + nums[i];
        for(int i=0;i<n;i++)
            pre[i]/=i+1;
        long[] suff = new long[n];
        suff[n-1] = 0;
        for(int i=n-2;i>=0;i--)
            suff[i]= nums[i+1]+suff[i+1];
        for(int i=0;i<nums.length-1;i++)
            suff[i]/=n-i-1;
        long k = Integer.MAX_VALUE;
        int t = 0;
        for(int i=0;i<n;i++){
            if(k>Math.abs(pre[i]-suff[i])){
                t = i;
                k = Math.abs(pre[i]-suff[i]);
            }
        }
        return t;
    }
}