import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    static long[][][][] dp;
    static char[] chs;
    static final char[] vowels = {'A', 'E', 'I', 'O', 'U'};

    private static boolean isVowel(char ch) {
        for (char v : vowels) {
            if (v == ch) return true;
        }
        return false;
    }

    private static long dfs(int lExists, int a, int b, int idx) {
        if (idx == chs.length) {
            return lExists;
        }
        if (dp[lExists][a][b][idx] != -1) return dp[lExists][a][b][idx];

        dp[lExists][a][b][idx] = 0;

        if (chs[idx] == '_') {
            for (char ch = 'A'; ch <= 'Z'; ch++) {
                if (ch == 'L' && a < 2) {
                    dp[lExists][a][b][idx] += dfs(1, a + 1, 0, idx + 1);
                }

                if (ch != 'L' && !isVowel(ch) && a < 2) {
                    dp[lExists][a][b][idx] += dfs(lExists, a + 1, 0, idx + 1);
                }

                if (b < 2 && isVowel(ch)) {
                    dp[lExists][a][b][idx] += dfs(lExists, 0, b + 1, idx + 1);
                }
            }
        } else {
            if (isVowel(chs[idx])) {
                if (b >= 2) return dp[lExists][a][b][idx] = 0;
                dp[lExists][a][b][idx] += dfs(lExists, 0, b + 1, idx + 1);
            } else {
                if (a >= 2) return dp[lExists][a][b][idx] = 0;
                dp[lExists][a][b][idx] += dfs(Math.max(lExists, chs[idx] == 'L' ? 1 : 0), a + 1, 0, idx + 1);
            }
        }

        return dp[lExists][a][b][idx];
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        chs = br.readLine().trim().toCharArray();
        dp = new long[2][3][3][chs.length];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    for (int a = 0; a < chs.length; a++) {
                        dp[i][j][k][a] = -1;
                    }
                }
            }
        }

        System.out.println(dfs(0, 0, 0, 0));
        /*
         * L을 무조건 포함, 자음 연속 3번 또는 모음 연속3번이 나오면 안됨
         * dp[i][j][k] := i는 현재까지의 L의 개수
         * j는 이전까지 연속으로 나온 자음의 개수
         * k는 이전까지 연속으로 나온 모음의 개수
         *
         * chs[m]이 L일 경우에는 이전까지의 모든 dp[i-1], dp[i]에 대해서 상태 전이가 발생함
         * dp[1]로 <- dp[0], dp[1]
         *
         * 현재가 자음이고 L이 아닌 경우, 모든 조건을 만족하여 끝까지 도달했을 때?
         * top-down 방식으로 접근하는 것이 직관적일 것 같음
         * _ 일 경우에는 현재상태에서 전이가 가능한지 확인
         *  이전까지의 연속된 자음 2개가 존재할 경우 자음 선택은 제외
         *
         */
    }
}
