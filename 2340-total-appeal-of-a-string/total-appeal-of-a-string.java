class Solution {
    public long appealSum(String s) {
        int n=s.length();
        long ans=0;
        int[] lastSeen=new int[26];
        Arrays.fill(lastSeen,-1);
        for(int i=0;i<n;i++)
        {
            int index=s.charAt(i)-'a';
            long leftchoice=i-lastSeen[index];
            long rightchoice=n-i;
            ans=ans+(leftchoice*rightchoice);
            lastSeen[index]=i;
            
        }
        return ans;
       
        
    }
}