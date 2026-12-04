class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0 , right = s.length()-1, res = -1;
        
        while(left<=right){
            if(s.charAt(left) == s.charAt(right)){
                res = left;
                break;
            }
            left++;
            right--;
        }
        return res;
    }
}