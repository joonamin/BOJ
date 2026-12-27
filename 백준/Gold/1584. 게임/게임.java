import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {

    static int N, M, board[][], dp[][];
    static Map<String, Integer> types = new HashMap<>();
    static int res = Integer.MAX_VALUE;
    static final int[][] dir = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    static {
        types.put("NORMAL", 0);
        types.put("WARN", 1);
        types.put("DANGER", 2);
    }

    private static void coloring(int x1, int y1, int x2, int y2, int type) {
        int minY, minX, maxY, maxX;
        if (x1 < x2) {
            minX = x1;
            maxX = x2;
        } else {
            minX = x2;
            maxX = x1;
        }
        if (y1 < y2) {
            minY = y1;
            maxY = y2;
        } else {
            minY = y2;
            maxY = y1;
        }

        for (int i = minY; i <= maxY; i++) {
            for (int j = minX; j <= maxX; j++) {
                board[i][j] = Math.max(board[i][j], type);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        board = new int[501][501];
        dp = new int[501][501];
        for (int[] d : dp) Arrays.fill(d, -1);

        int x1, y1, x2, y2;
        N = Integer.parseInt(br.readLine());
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            x1 = Integer.parseInt(st.nextToken());
            y1 = Integer.parseInt(st.nextToken());
            x2 = Integer.parseInt(st.nextToken());
            y2 = Integer.parseInt(st.nextToken());
            coloring(x1, y1, x2, y2, types.get("WARN"));
        }

        M = Integer.parseInt(br.readLine());
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            x1 = Integer.parseInt(st.nextToken());
            y1 = Integer.parseInt(st.nextToken());
            x2 = Integer.parseInt(st.nextToken());
            y2 = Integer.parseInt(st.nextToken());
            coloring(x1, y1, x2, y2, types.get("DANGER"));
        }

        int ans = getMinDist();
        if (ans == 0x3f3f3f3f) {
            ans = -1;
        }
        System.out.println(ans);
    }

    private static int getMinDist() {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int[][] dist = new int[501][501];
        for (int[] d : dist) Arrays.fill(d, 0x3f3f3f3f);
        // {acdist, r, c}
        dist[0][0] = 0;
        pq.add(new int[] {0, 0, 0});
        while (!pq.isEmpty()) {
            int[] polled = pq.poll();
            int acdist = polled[0], r = polled[1], c = polled[2];
            if (dist[r][c] < acdist) continue;
            for (int d = 0; d < dir.length; d++) {
                int nr = r + dir[d][0], nc = c + dir[d][1];
                if (nr < 0 || nc < 0 || nr > 500 || nc > 500 || board[nr][nc] == types.get("DANGER")) continue;
                if (dist[nr][nc] > acdist + (board[nr][nc] == types.get("WARN") ? 1 : 0)) {
                    dist[nr][nc] = acdist + (board[nr][nc] == types.get("WARN") ? 1 : 0);
                    pq.add(new int[] {dist[nr][nc], nr, nc});
                }
            }
        }
        return dist[500][500];
    }
}
