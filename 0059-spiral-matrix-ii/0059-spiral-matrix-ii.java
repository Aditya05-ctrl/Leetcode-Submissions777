class Solution {
    public int[][] generateMatrix(int n) {
        int matrix[][] = new int[n][n];
        int startrow = 0;
        int endrow = n - 1;
        int startcol = 0;
        int endcol = n - 1;
        int val = 1; //as we have to insert value starting from 1
        while (startrow <= endrow && startcol <= endcol) {
            for (int j = startcol; j <= endcol; j++) {
                matrix[startrow][j] = val; //adds first row elements col varies row remains fixed
                val++; //increment value
            }
            startrow += 1;
            for (int i = startrow; i <= endrow; i++) {
                matrix[i][endcol] = val;//adds last col elements row varies col remains fixed
                val++; //increment value
            }
            endcol -= 1;
            if (startrow <= endrow) {
                for (int j = endcol; j >= startcol; j--) {
                    matrix[endrow][j] = val;//adds last row elements row fixed col varies
                    val++; //increment value
                }
                endrow -= 1;
            }
            if (startcol <= endcol) {
                for (int i = endrow; i >= startrow; i--) {
                    matrix[i][startcol] = val; //adds first col elements col fixed row varies
                    val++; //increment value
                }
                startcol += 1;
            }
        }
        return matrix;
    }
}