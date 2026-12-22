class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int len = image.length;

         for ( int i = 0 ; i < len ; i++ ){
            for ( int j = 0 ; j < ( len / 2 ) ; j++){
                int temp = image[i][j];
                image[i][j] = image[i][len - j -1];
                image[i][len - j -1] = temp;
            }
        }
        for (int i = 0 ; i < len ; i++){
            for (int j = 0 ; j < len ; j++){
                if (image[i][j] == 0){
                    image[i][j] = 1;
                }
                else image[i][j] = 0;
            }
        }
        return image;
    }
}