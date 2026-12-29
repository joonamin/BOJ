import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {

    static int N, M;
    static boolean[] isPossible;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        N = Integer.parseInt(br.readLine());
        M = Integer.parseInt(br.readLine());
        isPossible = new boolean[10];
        Arrays.fill(isPossible, true);

        if (M > 0) {
            st = new StringTokenizer(br.readLine());
        } else st = null;
        for (int i = 0; i < M; i++) {
            int k = Integer.parseInt(st.nextToken());
            isPossible[k] = false;
        }
        System.out.println(solve());
    }

    private static int solve() {
        int ans = Math.abs(N - 100);

        for (int i = 0; i <= 999999; i++) {
            if (allOfExists(i)) {
                ans = Math.min(ans, count(i) + Math.abs(N - i));
            }
        }

        return ans;
    }

    private static int count(int n) {
        if (n == 0) return 1;
        int res = 0;
        while (n > 0) {
            res++;
            n /= 10;
        }
        return res;
    }

    private static boolean allOfExists(int n) {
        if (n == 0) return isPossible[0];
        while (n > 0) {
            if (!isPossible[n % 10]) return false;
            n /= 10;
        }
        return true;
    }
}
