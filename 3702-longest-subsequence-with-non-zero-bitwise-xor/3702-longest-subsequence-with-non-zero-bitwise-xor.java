class Solution {
    public int longestSubsequence(int[] nums) {
        int len = 0;
        int sum = 0;
        int zeros=0;
        for(int i=0;i<nums.length;i++){
            sum^=nums[i];
            len++;
            if(nums[i]==0){
                zeros++;
            }
            if(zeros == nums.length){
                return 0;
            }
            if(sum==0 && i==nums.length-1){
                return nums.length-1;
            }  
        } 
        return len;
    }
}