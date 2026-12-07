class Solution {
    public int maxProfit(int[] nums) {

        int min=nums[0];
        int max=0;

        for(int i=0; i<nums.length; i++){
            if(nums[i]<min){
                min=nums[i];
            }
            int currmax=nums[i]-min;
            if(currmax>max){
                max=currmax;
            }
        }
        return max;

        
    }
}