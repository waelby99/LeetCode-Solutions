class Solution {
    public String convertDateToBinary(String date) {
        StringBuilder sb = new StringBuilder();
        int f = 0 ;
        sb.append(Integer.toBinaryString(Integer.valueOf(date.substring(0,4))));
        sb.append("-");
        sb.append(Integer.toBinaryString(Integer.valueOf(date.substring(5,7))));
        sb.append("-");
        sb.append(Integer.toBinaryString(Integer.valueOf(date.substring(8,10))));
        return sb.toString();
    }
}