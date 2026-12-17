class Solution {
    public void f(int l,ArrayList<Integer> temp,int[] vis,List<List<Integer>> ans,int[] arr){
        if(l==arr.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(vis[i]==1) continue;
            vis[i]=1;
            temp.add(arr[i]);
            f(l+1,temp,vis,ans,arr);
            temp.remove(temp.size()-1);
            vis[i]=0;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
        int[] vis = new int[nums.length];
        f(0,temp,vis,ans,nums);
        return ans;
    }
}