class Solution {
    public int maxSubArray(int[] nums) {

        int sum=0, max=-10000;
        int numsSize=nums.length;

        for(int i=0; i<numsSize; i++){

            sum+=nums[i];

            if(sum>max)
                max=sum;

                if(sum<0)
                sum=0;
                
                }

                return max;
        
    }
}