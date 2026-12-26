import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {

    static int N, M, L;
    static int[] v;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        L = Integer.parseInt(st.nextToken());

        v = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            v[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(v);
        /*
         * 고속도로의 길이가 M일 때, 현재 위치(c)를 기준으로 c + K 구간 이내에 휴게소가 있다면
         * 별도로 휴게소를 건립하지 않음, 만약 휴게소가 없다면 c + K구간에 휴게소를 설치하고 c = c+k로 할당
         * 다음 휴게소는 어떻게 확인할 것인지...
         * idx, idx+1 구간에 대해서 v[idx+1]-v[idx] > k라면 [idx, idx + 1, idx +2] 구간에 대해서
         * 설치하고 진행, 총 개수 + 1,
         * 조건을 만족하기 위해서 세워야하는 휴게소의 개수가 M개 초과라면 불가능한 경우임
         * 300 -- (401) -- 701 -- (99) -- 800 (단, M = 1)
         * sol: 300
         * 300 -- 501 -- 701 -- 800 이렇게 세우면 그냥 201아님?
         */

        int l = 1, r = 1001, ans = -1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (test(m) <= M) {
                ans = m;
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        System.out.println(ans);
    }

    private static int test(int x) {
        int res = 0, cur = 0, nidx = 0, idx = -1;
        if (N > 0) {
            while (v[0] - cur > x) {
                res++;
                cur += x;
            }
            cur = v[0];
            nidx = 1;
            idx = 0;
        }
        while (cur < L) {
            if ((nidx > 0 && nidx < N && v[nidx] - cur > x) || (nidx >= N && L - cur > x)) {
                res++;
                cur = cur + x;
            } else if (nidx > 0 && nidx < N && v[nidx] - cur <= x) {
                cur = v[nidx];
                idx = nidx;
                nidx = nidx + 1;
            } else if (nidx >= N && L - cur <= x) {
                cur = L;
            } else {
                throw new Error("이거 여기 나오면 안됨");
            }
        }
        return res;
    }
}
