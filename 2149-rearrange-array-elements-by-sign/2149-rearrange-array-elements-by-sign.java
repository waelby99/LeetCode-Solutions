class Solution {
    public int[] rearrangeArray(int[] nums) {
        ArrayList<Integer> alp = new ArrayList<>();
        ArrayList<Integer> aln = new ArrayList<>();
        for(int n:nums){
            if(n < 0) {
                aln.add(n);
            }
            else alp.add(n);
        }
        for(int i = 0 ; i < nums.length ; i++){
            if ( i % 2 == 0){
                nums[i] = alp.get(i/2);
            }
            else if ( i % 2 != 0){
                nums[i] = aln.get(i/2);
            }
        }


        return nums;
    }
}