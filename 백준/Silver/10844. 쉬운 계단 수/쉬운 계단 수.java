import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    static int N, dp[][];
    static final int MOD = 1_000_000_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        N = Integer.parseInt(br.readLine());
        dp = new int[N][10];
        if (N == 1) {
            System.out.println(9);
            return;
        }
        dp[1][0] = 1; // [1, 0]
        dp[1][1] = 1; // [2, 1]
        dp[1][9] = 1; // [8, 9]
        for (int i = 2; i <= 8; i++) {
            dp[1][i] = 2;
        }
        // 첫째자리수가 0이 나오지 않음 -> 2번쨰 자리까지 결정되면 3번째 자리수부터는 규칙이 일정함
        for (int i = 2; i < N; i++) {
            for (int j = 0; j <= 9; j++) {
                dp[i][j] = (dp[i][j] % MOD + (j - 1 >= 0 ? dp[i - 1][j - 1] : 0) % MOD) % MOD;
                dp[i][j] = (dp[i][j] % MOD + (j + 1 < 10 ? dp[i - 1][j + 1] : 0) % MOD) % MOD;
            }
        }

        int ans = 0;
        for (int j = 0; j <= 9; j++) {
            ans = ((ans % MOD) + (dp[N - 1][j] % MOD)) % MOD;
        }
        System.out.println(ans);
    }
}
