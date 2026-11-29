/*
특정 칸에서 목적지까지 가는 경우의 수를 dp로 저장해서 업데이트
*/
import java.util.*;
import java.io.*;
class Main {
    static int N, M;
    static int[][] board, dp;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    public static void main (String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        board = new int[N][M];
        dp = new int[N][M];

        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        for(int i = 0; i < N; i++) {
            Arrays.fill(dp[i], -1);
        }

        System.out.println(dfs(0, 0));
        
        
    }
    static int dfs(int row, int col) {
        // System.out.println(row + ", " + col + " 탐색");
        if(row == N-1 && col == M-1) return 1;
        if(dp[row][col] != -1) return dp[row][col];
        int distSum = 0;
        for(int i = 0; i < 4; i++) {
            int nr = row + dr[i];
            int nc = col + dc[i];
            if(nr < 0 || nr >= N || nc < 0 || nc >= M) continue;
            if(board[nr][nc] >= board[row][col]) continue; // 더 낮은 지점으로만 이동 가능
            distSum += dp[nr][nc] == -1 ? dfs(nr, nc) : dp[nr][nc];
        }
        // System.out.println(row + ", " + col + ": " + distSum);
        return dp[row][col] = distSum;
    }
}