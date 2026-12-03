class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int[] res = new int[2];
        for(int i = 0 ; i < nums.length ; i++ ){
            hm.put(nums[i], hm.getOrDefault(nums[i],0)+1);
        }
        int j = 0;
        for (Integer i : hm.keySet()) {
            if (hm.get(i)==2){
                res[j] = i;
                j++;
            }
        }

        return res;
    }
}