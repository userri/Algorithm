import java.util.*;
import java.io.*;
class Main {
    static int N, M;
    static int[][] board;
    static int[][][] block;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        board = new int[N][M];
        block = new int[5][][];
        block[0] = new int[][]{{0, 1}, {0, 2}, {0, 3}};
        block[1] = new int[][]{{0, 1}, {1, 0}, {1, 1}};
        block[2] = new int[][]{{1, 0}, {2, 0}, {2, 1}};
        block[3] = new int[][]{{1, 0}, {1, 1}, {2, 1}};
        block[4] = new int[][]{{0, 1}, {0, 2}, {1, 1}};
        

        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int answer = 0;
        for(int i = 0; i < N; i++) {
            for(int j = 0; j < M; j++) {
                for(int[][] b: block) {
                    int sum = board[i][j];
                    for(int[] cell: b) {
                        int ni = i + cell[0];
                        int nj = j + cell[1];
                        if(ni < 0 || ni >= N || nj < 0 || nj >= M) break;
                        sum += board[ni][nj];
                    }
                    answer = Math.max(sum, answer);
                    sum = board[i][j];
                    for(int[] cell: b) {
                        int ni = i - cell[0];
                        int nj = j + cell[1];
                        if(ni < 0 || ni >= N || nj < 0 || nj >= M) break;
                        sum += board[ni][nj];
                    }
                    answer = Math.max(sum, answer);
                    sum = board[i][j];
                    for(int[] cell: b) {
                        int ni = i + cell[0];
                        int nj = j - cell[1];
                        if(ni < 0 || ni >= N || nj < 0 || nj >= M) break;
                        sum += board[ni][nj];
                    }
                    answer = Math.max(sum, answer);
                    sum = board[i][j];
                    for(int[] cell: b) {
                        int ni = i - cell[0];
                        int nj = j - cell[1];
                        if(ni < 0 || ni >= N || nj < 0 || nj >= M) break;
                        sum += board[ni][nj];
                    }
                    answer = Math.max(sum, answer);
                    sum = board[i][j];
                    for(int[] cell: b) {
                        int ni = i + cell[1];
                        int nj = j + cell[0];
                        if(ni < 0 || ni >= N || nj < 0 || nj >= M) break;
                        sum += board[ni][nj];
                    }
                    answer = Math.max(sum, answer);
                    sum = board[i][j];
                    for(int[] cell: b) {
                        int ni = i - cell[1];
                        int nj = j + cell[0];
                        if(ni < 0 || ni >= N || nj < 0 || nj >= M) break;
                        sum += board[ni][nj];
                    }
                    answer = Math.max(sum, answer);
                    sum = board[i][j];
                    for(int[] cell: b) {
                        int ni = i + cell[1];
                        int nj = j - cell[0];
                        if(ni < 0 || ni >= N || nj < 0 || nj >= M) break;
                        sum += board[ni][nj];
                    }
                    answer = Math.max(sum, answer);
                    sum = board[i][j];
                    for(int[] cell: b) {
                        int ni = i - cell[1];
                        int nj = j - cell[0];
                        if(ni < 0 || ni >= N || nj < 0 || nj >= M) break;
                        sum += board[ni][nj];
                    }
                    answer = Math.max(sum, answer);
                }
            }
        }
        System.out.println(answer);
    }
}