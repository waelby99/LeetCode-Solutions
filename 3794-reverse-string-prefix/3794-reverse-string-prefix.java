class Solution {
    public String reversePrefix(String s, int k) {
        char[] chars = s.toCharArray();
        for(int i = 0 ; i < k / 2 ; i++ ){
            char tmp = chars[i];
            chars[i] = chars[k - i - 1];
            chars[k - i - 1] = tmp;
        }
        
        return new String(chars);
    }
}