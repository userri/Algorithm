import java.util.*;
import java.io.*;
class Main {
    static int N;
    static int[] honey, sum;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        honey = new int[N]; sum = new int[N];

        for(int i = 0; i < N; i++) {
            honey[i] = Integer.parseInt(st.nextToken());
            if(i == 0) sum[i] = honey[i];
            else sum[i] = sum[i - 1] + honey[i];
        }
        // System.out.println(Arrays.toString(honey));
        // System.out.println(Arrays.toString(sum));

        // 통이 가장 왼쪽에 있거나 가장 오른쪽에 있어야 최대
        int answer = 0;
        for(int i = 1; i < N-1; i++) {
            int beeA = sum[N-1] - sum[0] - honey[i];
            int beeB = sum[N-1] - sum[i];
            // System.out.println(i + ": " + beeA + " + " + beeB);
            answer = Math.max(answer, beeA + beeB);
        }
        for(int i = 1; i < N-1; i++) {
            int beeA = sum[i-1];
            int beeB = sum[N-2] - honey[i];
            // System.out.println(i + ": " + beeA + " + " + beeB);
            answer = Math.max(answer, beeA + beeB);
        }
        for(int i = 1; i < N-1; i++) {
            int bee = sum[i] - sum[0] + sum[N-2] - sum[i-1];
            answer = Math.max(answer, bee);
        }
        System.out.println(answer);

        
    }
}