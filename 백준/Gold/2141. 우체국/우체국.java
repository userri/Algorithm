import java.util.*;
import java.io.*;
class Main {
    static int N, answer;
    static long left = 0, right = 0;
    static int[][] town;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        StringTokenizer st;
        town = new int[N][2];

        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            town[i][0] = Integer.parseInt(st.nextToken());
            town[i][1] = Integer.parseInt(st.nextToken());
            right += town[i][1];
        }
        // 마을위치 오름차순
        Arrays.sort(town, (a, b) -> Integer.compare(a[0] , b[0]));
        left = town[0][1];
        right -= left;
        
        // 우체국이 첫번째 마을인 때를 기준으로 거리의 합 초기화
        answer = town[0][0];

        for(int i = 1; i < N; i++) {
            if(left >= right) break;
            answer = town[i][0];
            left += town[i][1];
            right -= town[i][1];
        }

        System.out.println(answer);
    }
}