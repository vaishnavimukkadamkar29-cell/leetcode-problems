class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],i);
        }
        for(int[] row:operations)
        {
            for(int i=0;i<row.length-1;i++)
            {
                if(map.containsKey(row[i]))
                {
                    int value=map.get(row[i]);
                    int temp=nums[value];
                    nums[value]=row[i+1];
                    map.put(row[i+1],value);
                }
            }
        }
        return nums;
    }
}