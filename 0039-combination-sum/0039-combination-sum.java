class Solution {
    public void f(int i,int target,int[] arr,ArrayList<Integer> temp,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(i == arr.length) return;
        //pick case
        if(arr[i]<=target){
            temp.add(arr[i]);
            f(i,target-arr[i],arr,temp,ans);
            temp.remove(temp.size()-1);
        }

        //not pick case
        f(i+1,target,arr,temp,ans);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
        f(0,target,candidates,temp,ans);
        return ans;
    }
}