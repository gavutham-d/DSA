import java.util.*;
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        Hashtable<Integer, Integer> ht = new Hashtable<>();
        for(int i=0;i<n;i++){
            ht.put(nums[i],i);
        }
        for(int[] op: operations){
            int oldval = op[0];
            int newval = op[1];
            int idx = ht.get(oldval);
            nums[idx] = newval;
            ht.remove(oldval);
            ht.put(newval,idx);
        }
        return nums;
    }
}