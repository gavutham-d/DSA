class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> mp = new HashMap<>();
        for(char ch: s.toCharArray())
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        if(mp.size()<=k) return 0;
        List<Integer> freq = new ArrayList<>(mp.values());
        Collections.sort(freq);
        int dlt = 0;
        int remove = mp.size()-k;
        for(int i=0;i<remove;i++)
            dlt+=freq.get(i);
        return dlt;
    }
}