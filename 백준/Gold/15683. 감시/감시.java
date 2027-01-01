/*
사각지대의 최소 크기를 구하는 프로그램을 작성하라
cctv별 방향 가짓수
1) 4가지
2) 2가지
3) 4가지
4) 4가지
5) 1가지

지도의 cctv가 있는 칸마다 완탐을 해보자
4^64 = 2^128 = 1024^12 흠.. 되나?
*/
import java.util.*;
import java.io.*;
class Main {
    static int N, M, maxUnseen = 0;
    static int[][] map;
    static boolean[][] checked;
    static int[][] minMap;
    // 상우하좌(회전)
    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        map = new int[N][M];
        minMap = new int[N][M];
        checked = new boolean[N][M]; // cctv 중복 검사 방지를 위한 배열

        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j] == 0) maxUnseen++;
                minMap[i][j] = N*M; // 최대값으로 초기화
            }
        }
        // for(int i = 0; i < N; i++) System.out.println(Arrays.toString(map[i]));

        monitor(0, 0, maxUnseen);
        System.out.println(maxUnseen);
    }

    static void monitor(int row, int col, int num) {
        maxUnseen = Math.min(maxUnseen, num);
        // 남은 사각지대가 0이면 리턴
        if(num == 0) return;
     // System.out.println("***** " + row + ", " + col + " 잔여칸: " + num + " ******");
        // for(int i = 0; i < N; i++) System.out.println(Arrays.toString(map[i]));
        // if(row == 3 && col == 3) {
        //     for(int i = 0; i < N; i++) System.out.println(Arrays.toString(map[i]));
        //     System.out.println();
        // }
        for(int i = row; i < N; i++) {
            boolean flag = false;
            for(int j = 0; j < M; j++) {
                int cctv = map[i][j];
                // cctv 일 때만(1~5) 검사
                if(cctv < 1 || cctv > 5) continue;
                if(checked[i][j]) continue;
                checked[i][j] = true;
                if(cctv == 1) {
                    for(int d = 0; d < 4; d++) {
                     // System.out.println(i + ", " + j + ": " + d + " 방향 검사");
                        int newSeen = see(i, j, d);
                        monitor(i, j, num - newSeen);
                        unSee(i, j, d);
                    }
                } 
                else if (cctv == 2) {
                    // 상하
                 // System.out.println(i + ", " + j + ": 상하 검사");
                    int n1 = see(i, j, 0); int n2 = see(i, j, 2);
                    monitor(i, j, num - n1 - n2);
                    unSee(i, j, 0); unSee(i, j, 2);
                    // 좌우
                 // System.out.println(i + ", " + j + ": 좌우 검사");
                    int n3 = see(i, j, 1); int n4 = see(i, j, 3);
                    monitor(i, j, num - n3 - n4);
                    unSee(i, j, 1); unSee(i, j, 3);
                } else if (cctv == 3) {
                    int before = see(i, j, 0);
                    int after = 0 ;
                    // (0,1) 방향, (1,2) 방향, (2,3) 방향
                    for(int d = 1; d < 4; d++) {
                        after = see(i, j, d);
                     // System.out.println(i + ", " + j + ": " + (d-1) + ", " + d + ": " + " 방향 검사");
                        monitor(i, j, num - before - after);
                        unSee(i, j, d - 1);
                        before = after;
                    }
                    // (3,0) 방향
                    // System.out.println(i + ", " + j + ": " +  "3, 0 방향 검사");
                    after = see(i, j, 0);
                    monitor(i, j, num - before - after);
                    unSee(i, j, 0); unSee(i, j, 3);
                    
                } else if (cctv == 4) {
                    int total = 0;
                    for(int d = 0; d < 4; d++) {
                        total += see(i, j, d);
                    }
                    // System.out.println("total: " + total);
                    for(int d = 0; d < 4; d++) {
                     // System.out.println(i + ", " + j + ": " +  d +  " 제외한 방향 검사");
                        int unSeeCnt = unSee(i, j, d);
                        // System.out.println("unSeeCnt: " + unSeeCnt);
                        monitor(i, j, num - (total - unSeeCnt));
                        see(i, j, d);
                    }
                    for(int d = 0; d < 4; d++) 
                        unSee(i, j, d);
                } else if (cctv == 5) {
                 // System.out.println(i + ", " + j + " 전방향 검사");
                    int total = 0;
                    for(int d = 0; d < 4; d++) {
                        total += see(i, j, d);
                    }
                    monitor(i, j, num - total);
                    for(int d = 0; d < 4; d++)
                        unSee(i, j, d);
                }
                checked[i][j] = false;
                flag = true;
                break;
            }
            if(flag) break;
        }
        
    }

    
    static int see(int r, int c, int dir) {
        int cnt = 0;
        // 0이하이면 칸 수를 -1씩 하면서 봤음을 표시
        int row = r; int col = c;
        while(true) {
            row += dr[dir];
            col += dc[dir];
            if(!inRange(row, col)) break;
            if(map[row][col] == 6) break;
            if(map[row][col] <= 0) {
                map[row][col]--;
                if(map[row][col] == -1) cnt++; // 새로 감시한 칸 카운트
            }
        }
        // System.out.println(r + ", " + c + ": " + dir + " 방향에서 " + cnt + " 개 감시");
        return cnt;
    }
    static int unSee(int r, int c, int dir) {
        int cnt = 0;
        int row = r; int col = c;
        while(true) {
            row += dr[dir];
            col += dc[dir];
            if(!inRange(row, col)) break;
            if(map[row][col] == 6) break;
            if(map[row][col] < 0) { // 이미 한번 본 칸만 횟수 되돌리기
                map[row][col]++;
                if(map[row][col] == 0) cnt++; // 완전히 감시 해제된 칸 카운트
            };
        }
        // System.out.println(r + ", " + c + ": " + dir + " 방향에서 " + cnt + " 개 감시해제");
        return cnt;
    }
    static boolean inRange(int row, int col) {
        return row >= 0 && row < N && col >= 0 && col < M;
    }
}