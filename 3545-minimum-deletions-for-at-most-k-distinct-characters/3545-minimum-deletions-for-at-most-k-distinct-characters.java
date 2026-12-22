class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> mp = new HashMap<>();
        for(char ch: s.toCharArray()){
            if(mp.containsKey(ch)){
                mp.put(ch,mp.getOrDefault(ch,0)+1);
            }
            else mp.put(ch,1);
        }
        if(k>=mp.size()) return 0;
        else{
            int size = 0;
            while(k<mp.size()){
                int min = Collections.min(mp.values());
                size +=min;
                mp.values().remove(min);
            }
            return size;
        }
    }
}