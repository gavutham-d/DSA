class Solution {
    public int maxLevel(int x, int fast, int slow, int t) {
        if(x>=100) return 100;
        if(x>=70){
            int val = t/slow;
            return Math.min(100,x+=val);
        }
        int level = 70 - x;
        long time = (long) level * fast;
        if(t<time) return x + (t/fast);
        long remain = t - time;
        long extra = remain / slow;
        return (int) Math.min(100L,(70L + extra));
    }
}