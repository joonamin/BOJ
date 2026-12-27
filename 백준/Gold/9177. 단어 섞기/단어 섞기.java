import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    static int N;
    static List<char[]> list;

    static final int IMP = -1;
    static StringBuilder sb = new StringBuilder();

    static boolean solve() {
        int[][] dp = new int[list.get(0).length + 1][list.get(1).length + 1];
        for (int[] d : dp) Arrays.fill(d, IMP);
        dp[0][0] = 1;

        for (int i = 0; i <= list.get(0).length; i++) {
            for (int j = 0; j <= list.get(1).length; j++) {
                if (i == 0 && j == 0) continue;
                char tgt = list.get(2)[i + j - 1];
                if (i > 0 && list.get(0)[i - 1] == tgt) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - 1][j]);
                }
                if (j > 0 && list.get(1)[j - 1] == tgt) {
                    dp[i][j] = Math.max(dp[i][j], dp[i][j - 1]);
                }
            }
        }
        return dp[list.get(0).length][list.get(1).length] != IMP;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        N = Integer.parseInt(br.readLine());
        for (int i = 0; i < N; i++) {
            list = new ArrayList<>();
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 3; j++) {
                list.add(st.nextToken().trim().toCharArray());
            }
            sb.append(String.format("Data set %d: %s", (i + 1), solve() ? "yes" : "no"))
                    .append("\n");
        }
        System.out.println(sb);
    }
}
