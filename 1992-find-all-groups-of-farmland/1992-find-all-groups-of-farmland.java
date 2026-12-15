class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        boolean[][] visited = new boolean[m][n];
        java.util.List<int[]> result = new java.util.ArrayList<>();

        int[] dr = {0, 1};
        int[] dc = {1, 0};

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !visited[i][j]) {
                    int[] bounds = {i, j, i, j};

                    dfs(land, visited, i, j, bounds);

                    result.add(bounds);
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int[][] land, boolean[][] visited,
                     int r, int c, int[] bounds) {

        int m = land.length;
        int n = land[0].length;

        if (r < 0 || c < 0 || r >= m || c >= n ||
            land[r][c] == 0 || visited[r][c]) {
            return;
        }

        visited[r][c] = true;

        bounds[0] = Math.min(bounds[0], r);
        bounds[1] = Math.min(bounds[1], c);
        bounds[2] = Math.max(bounds[2], r);
        bounds[3] = Math.max(bounds[3], c);

        dfs(land, visited, r + 1, c, bounds);
        dfs(land, visited, r - 1, c, bounds);
        dfs(land, visited, r, c + 1, bounds);
        dfs(land, visited, r, c - 1, bounds);
    }
}