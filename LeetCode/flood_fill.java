// Flood Fill [Easy]
// https://leetcode.com/problems/flood-fill/

class Solution {
    static void dfs(int[][] image , int sr , int sc , int color,int imgcolor){
    if (sr < 0 || sc < 0 ||
        sr >= image.length ||
        sc >= image[0].length) {
        return;
    }

        if(image[sr][sc]!=imgcolor){
            return;
        }

        image[sr][sc] = color;

        dfs(image,sr-1,sc,color,imgcolor);
        dfs(image,sr,sc-1,color,imgcolor);
        dfs(image,sr+1,sc,color,imgcolor);
        dfs(image,sr,sc+1,color,imgcolor);

    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
      

        int imgcolor = image[sr][sc];
        if(color == imgcolor){
            return image;
        }

        dfs(image,sr,sc,color,imgcolor);
        return image;
    }
}

