
public class leetcode79 {
    int m;
    int n;
    int[] dx;
    int[] dy;
    boolean[][] vis;

    public boolean exist(char[][] board, String word) {
        m = board.length;
        n = board[0].length;
        vis = new boolean[m][n];
        dx = new int[] { -1, 1, 0, 0 };
        dy = new int[] { 0, 0, -1, 1 };
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dfs(board, word, 0, i, j)) {
                    return true;
                }
            }
        }
        return false;
    }

    boolean dfs(char[][] board, String word, int i, int x, int y) {
        if (i == word.length()) {
            return true;
        }
        if (x < 0 || x >= m || y < 0 || y >= n || vis[x][y]) {
            return false;
        }
        boolean flag = false;
        if (board[x][y] == word.charAt(i)) {
            vis[x][y] = true;
            for (int j = 0; j < 4; j++) {
                if (dfs(board, word, i + 1, x + dx[j], y + dy[j])) {
                    flag = true;
                    break;
                }
            }
            vis[x][y] = false;
        }
        return flag;
    }
}