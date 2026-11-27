import java.io.*;
import java.util.*;

public class BGrapefruitJuice {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens())
            st = new StringTokenizer(br.readLine());
        return st.nextToken();
    }

    static int nextInt() throws IOException {
        return Integer.parseInt(next());
    }

    static long nextLong() throws IOException {
        return Long.parseLong(next());
    }

    static void solve() throws IOException {
        int n = nextInt();
        int k = nextInt();
        long p = nextLong();

        long[] arr = new long[n];

        long total = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = nextLong();
            total += arr[i];
        }

        Arrays.sort(arr);

        long ans = total;
        long juiceSum = 0;

        for (int i = 0; i + k <= n; i += k) {
            juiceSum += arr[i];

            for (int j = i + 1; j < i + k; j++) {
                juiceSum += arr[j];
            }

            long curr = total - juiceSum + ((long)(i / k + 1) * p);
            //out.prinltn(curr);

            ans = Math.max(ans, curr);
        }

        out.println(ans);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();

        while (t-- > 0) solve();

        out.flush();
    }
}