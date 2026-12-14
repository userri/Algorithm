import java.util.*;
import java.io.*;
class Main {
    static int N, K;
    static int[] dp;
    static int[][] prod;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        prod = new int[N][2];
        dp = new int[K + 1]; // dp[i]: 무게 ikg에서의 최대 가치 저장
        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int w = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            prod[i][0] = w; prod[i][1] = v;
        }

        for(int i = 0; i < N; i++) {
            int w = prod[i][0];
            int v = prod[i][1];
            for(int j = K; j - w >= 0; j--) {
                dp[j] = Math.max(dp[j], dp[j - w] + v);
            }
        }
        System.out.println(dp[K]);
    }
}