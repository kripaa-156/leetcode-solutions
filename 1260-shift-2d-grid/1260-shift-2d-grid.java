class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m=grid.length;
        int n=grid[0].length;
        List<List<Integer>>ans=new ArrayList<>();
        int[][] result = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int index = i * n + j;
                int newIndex = (index + k) % (m * n);
                int newRow = newIndex / n;
                int newCol = newIndex % n;
                result[newRow][newCol] = grid[i][j];
            }
        }
        for (int i = 0; i < result.length; i++) {
            List<Integer> row = new ArrayList<>();

            for (int j = 0; j < result[0].length; j++) {
                row.add(result[i][j]);
            }

            ans.add(row);
        }
        return ans;
    }
}
