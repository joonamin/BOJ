import java.io.*;
import java.util.*;
import java.util.function.*;

public class Main {

    static int C;
    static long TLE = 100_000_000L;
    static Map<String, BiPredicate<Long, Long>> fnMap = Map.of(
            "O(N)", (n, limit) -> n <= limit,
            "O(N^2)", (n, limit) -> n * n <= limit,
            "O(N^3)", (n, limit) -> n <= 1000 && n * n * n <= limit,
            "O(2^N)", (n, limit) -> n < 30 && (1L << n) <= limit,
            "O(N!)",
                    (n, limit) -> {
                        long res = 1L;
                        for (long i = 1; i <= n; i++) {
                            res *= i;
                            if (res > limit) {
                                return false;
                            }
                        }
                        return true;
                    });

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        C = Integer.parseInt(br.readLine());
        while (C-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            long N = Long.parseLong(st.nextToken());
            long T = Long.parseLong(st.nextToken());
            long L = Long.parseLong(st.nextToken());

            long limit = (L * TLE) / T;
            sb.append(fnMap.get(S).test(N, limit) ? "May Pass." : "TLE!").append('\n');
        }
        System.out.print(sb);
    }
}
