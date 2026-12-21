class Solution {
    public int countPairs(List<Integer> nums, int target) {
       int count = 0 , n = nums.size();
       for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < n; j++){
                if ((i < j) && (nums.get(i) + nums.get(j) < target)){
                    count++;
                }
            }
       }

       return count;
    }
}