class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer>result=new ArrayList<>();
        int n=matrix.length;//counts no. of rows
        int m=matrix[0].length;//counts no,of columns
        int startrow=0;
        int endrow=n-1;
        int startcol=0;
        int endcol=m-1;
        while(startrow<=endrow && startcol<=endcol){
            for(int j=startcol;j<=endcol;j++){
                result.add(matrix[startrow][j]); //adds first row elements col varies row remains fixed
            }
            startrow+=1;
            for(int i=startrow;i<=endrow;i++){
                result.add(matrix[i][endcol]);//adds last col elements row varies col remains fixed
            }
            endcol-=1;
            if(startrow<=endrow){
                for(int j=endcol;j>=startcol;j--){
                    result.add(matrix[endrow][j]);//adds last row elements row fixed col varies
                }
                endrow-=1;
            }
            if(startcol<=endcol){
                for(int i=endrow;i>=startrow;i--){
                    result.add(matrix[i][startcol]); //adds first col elements col fixed row varies
                }
                startcol+=1;
            }
        }
        return result;
    }
}