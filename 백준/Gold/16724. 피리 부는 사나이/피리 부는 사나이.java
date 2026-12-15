import java.util.*;
import java.io.*;
class Main {
    static int N, M;
    static Map<Character, int[]> map;
    static char[][] board;
    static int[][] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        map = new HashMap<>();
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        board = new char[N][M];
        visited = new int[N][M];

        map.put('U', new int[]{-1, 0});
        map.put('D', new int[]{1, 0}); 
        map.put('L', new int[]{0, -1});
        map.put('R', new int[]{0, 1});

        for(int i = 0; i < N; i++) {
            String s = br.readLine();
            for(int j = 0; j < M; j++) {
                board[i][j] = s.charAt(j);
            }
        }
        // for(int i = 0; i < N; i++) System.out.println(Arrays.toString(board[i]));

        int answer = 0;
        int cnt = 0;
        for(int i = 0; i < N; i++) {
            for(int j = 0; j < M; j++) {
                if(visited[i][j] == 0) {
                    // System.out.println(i + ", " + j + " 방문");
                    if(dfs(i, j, ++cnt)) answer++;
                }
            }
        }
        
        System.out.println(answer);
        
    }
    static boolean dfs(int i, int j, int cnt) {
        while(visited[i][j] == 0) {
            visited[i][j] = cnt;
            int ni = i + map.get(board[i][j])[0];
            int nj = j + map.get(board[i][j])[1];
            i = ni; j = nj;
            if(visited[i][j] != 0 && visited[i][j] != cnt) return false;
        }
        return true;
    }
}