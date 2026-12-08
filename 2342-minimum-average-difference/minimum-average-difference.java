class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] prefixsum=new long[n];
        long[] suffixsum=new long[n];
        prefixsum[0]=nums[0];
        int ans=0;
        for(int i=1;i<n;i++)
        {
            prefixsum[i]=prefixsum[i-1]+nums[i];
        }
        suffixsum[n-1]=0;

        for(int i=n-2;i>=0;i--)
        {
            suffixsum[i]=suffixsum[i+1]+nums[i+1];
        }
        long diff=Long.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            long leftavg=prefixsum[i]/(i+1);
            long rightavg;
            if(i==n-1)
            {
                rightavg=0;
            }
            else{
                rightavg=suffixsum[i]/(n-i-1);
            }
            long absdiff=Math.abs(leftavg-rightavg);
            if(absdiff<diff)
            {
                diff=absdiff;
                ans=i;
            }



        }
        return ans;


        
    }
}