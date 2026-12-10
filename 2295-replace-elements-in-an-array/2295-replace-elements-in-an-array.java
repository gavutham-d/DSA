class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        HashMap <Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++)
            hm.put(nums[i],i);
        for(int i=0;i<m;i++){
            int idx = hm.get(operations[i][0]);
            nums[idx] = operations[i][1];
            hm.remove(operations[i][0]);
            hm.put(operations[i][1],idx);
        }
        return nums;
    }
}