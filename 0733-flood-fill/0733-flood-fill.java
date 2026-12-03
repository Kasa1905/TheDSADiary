class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc]==color){
            return image;
        }
        boolean[][] visit = new boolean[image.length][image[0].length];
        helper(image, sr, sc, color, visit, image[sr][sc]);
        return image;
    }

    public static void helper(int[][] image, int sr, int sc, int color, boolean[][] visit, int originalColor){
            if (sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length || visit[sr][sc] || image[sr][sc] != originalColor) {
                return;
            }
        visit[sr][sc] = true;
        image[sr][sc] = color;
        helper(image, sr, sc - 1, color, visit, originalColor);
        helper(image, sr, sc + 1, color, visit, originalColor);
        helper(image, sr - 1, sc, color, visit, originalColor);
        helper(image, sr + 1, sc, color, visit, originalColor);

    }
}