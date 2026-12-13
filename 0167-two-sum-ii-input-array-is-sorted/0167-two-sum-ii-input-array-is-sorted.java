class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n1 = 0;
        int n2 = numbers.length-1;
        while(n1<n2){
            int sum = numbers[n1]+numbers[n2];
            if(sum==target) return new int[]{n1+1,n2+1};
            else if(sum<target) n1++;
            else n2--;
        }
        return new int[]{-1,-1};
    }
}