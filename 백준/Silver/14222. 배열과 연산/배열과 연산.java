import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    static int N, K, A[];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        A = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(A);
        boolean[] used = new boolean[N + 1];
        for (int i = 0; i < A.length; i++) {
            int k = A[i];
            while (k <= N && used[k]) {
                k += K;
            }
            if (k <= N) {
                used[k] = true;
            }
        }
        boolean flag = true;
        for (int i = 1; i <= N; i++) {
            if (!used[i]) {
                flag = false;
                break;
            }
        }
        System.out.println(flag ? 1 : 0);
    }
}
