class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        long max1=0;
        long max2=0;
        for(int num:nums)
        {
            long absVal=Math.abs((long)num);
            if(absVal>max1)
            {
                max2=max1;
                max1=absVal;
            }
            else if(max2<absVal)
            {
                max2=absVal;
            }
        }
        return max1*max2*100000L;
       
    }
}