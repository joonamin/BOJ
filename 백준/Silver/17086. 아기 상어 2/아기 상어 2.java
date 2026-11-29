import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {

    static int N, M;
    static int[][] board;
    static int[][] dist;
    static final int[][] dir = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}, {-1, 1}, {-1, -1}, {1, -1}, {1, 1}};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        Queue<int[]> q = new ArrayDeque<>();
        board = new int[N][M];
        dist = new int[N][M];
        for (int[] d : dist) Arrays.fill(d, 0x3f3f3f3f);
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
                if (board[i][j] == 1) {
                    dist[i][j] = 0;
                    q.add(new int[] {i, j, 0});
                }
            }
        }
        while (!q.isEmpty()) {
            int[] polled = q.poll();
            int r = polled[0], c = polled[1], acdist = polled[2];
            if (dist[r][c] < acdist) continue;
            for (int d = 0; d < dir.length; d++) {
                int nr = r + dir[d][0], nc = c + dir[d][1];
                if (nr < 0 || nc < 0 || nr >= N || nc >= M || dist[nr][nc] <= acdist + 1) continue;
                dist[nr][nc] = acdist + 1;
                q.add(new int[] {nr, nc, acdist + 1});
            }
        }

        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                ans = Math.max(ans, dist[i][j]);
            }
        }
        System.out.println(ans);
    }
}
