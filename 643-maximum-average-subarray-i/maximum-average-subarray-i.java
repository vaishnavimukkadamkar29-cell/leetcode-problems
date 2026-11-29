class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        double maxsum=0;
        if(n==1)
        {
            maxsum=((double)nums[0])/k;
            return maxsum;
        }
        for(int i=0;i<k;i++)
        {
            maxsum+=nums[i];
        }
        double currentsum=maxsum;
        int j=0;
        for(int i=k;i<n;i++)
        {
            currentsum=currentsum+nums[i]-nums[j];
            maxsum=Math.max(currentsum,maxsum);
            j++;
        }
        return maxsum/k;

        
        
    }
}