
class Solution {
    int minRow, minCol, maxRow, maxCol;

    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        boolean[][] visited = new boolean[m][n];

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !visited[i][j]) {

                    minRow = maxRow = i;
                    minCol = maxCol = j;

                    dfs(i, j, land, visited);

                    ans.add(new int[]{
                        minRow, minCol, maxRow, maxCol
                    });
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }

    void dfs(int i, int j, int[][] land, boolean[][] visited) {

        int m = land.length;
        int n = land[0].length;

        if (i < 0 || j < 0 || i >= m || j >= n ||
            land[i][j] == 0 || visited[i][j]) {
            return;
        }

        visited[i][j] = true;

        minRow = Math.min(minRow, i);
        minCol = Math.min(minCol, j);
        maxRow = Math.max(maxRow, i);
        maxCol = Math.max(maxCol, j);

        dfs(i + 1, j, land, visited);
        dfs(i - 1, j, land, visited);
        dfs(i, j + 1, land, visited);
        dfs(i, j - 1, land, visited);
    }
}
