class Solution {
    public long appealSum(String s) {
        int n=s.length();
        long ans=0;
        HashMap<Character,Integer> lastSeen=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            long prevIndex=lastSeen.getOrDefault(ch,-1);
            long leftchoice=i-prevIndex;
            long rightchoice=n-i;
            ans=ans+(leftchoice*rightchoice);
            lastSeen.put(ch,i);
            
        }
        return ans;
       
        
    }
}