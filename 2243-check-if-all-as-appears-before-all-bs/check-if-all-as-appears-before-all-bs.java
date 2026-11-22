class Solution {
    public boolean checkString(String s) {
       int n=s.length();
       boolean ans=true;
       boolean seenB=false;
       for(int i=0;i<n;i++)
       {
        if(s.charAt(i)=='b')
        {
            seenB=true;
        }
        if(s.charAt(i)=='a' && seenB==true)
        {
            return false;
        }
       }
       return ans;
    }
}