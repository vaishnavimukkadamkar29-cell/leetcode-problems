class Solution {
    public int minDeletion(String s, int k) {
        int ans=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
       List<Integer> freq=new ArrayList<>(map.values());
       Collections.sort(freq);
       int toremove=freq.size()-k;
       for(int i=0;i<toremove;i++)
       {
        ans+=freq.get(i);
       }
       return ans;
    }
}