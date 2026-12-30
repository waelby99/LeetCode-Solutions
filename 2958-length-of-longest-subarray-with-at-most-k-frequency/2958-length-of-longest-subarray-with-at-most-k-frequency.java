class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int big=0;
        int j=0;
        for(int i=0;i<nums.length;i++){

            if (hm.containsKey(nums[i])) {
                hm.put(nums[i], hm.get(nums[i]) + 1);
            }
            else {
                hm.put(nums[i], 1);
            }
            j++;
            while (hm.get(nums[i])>k) {
                int first=nums[i-j+1];
                hm.put(first,hm.get(first)-1);
                j--;
            }
            if (j>big) {
                big=j;
            }
        
        }

        return big;
    }
}