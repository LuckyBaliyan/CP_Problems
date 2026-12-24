import java.io.*;
import java.util.*;

public class CWhoClapped {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
        return st.nextToken();
    }

    static int nextInt() throws IOException {
        return Integer.parseInt(next());
    }

    static void solve() throws IOException {
        int n = nextInt();
        int[] hq = new int[n];

        for (int i = 0; i < n; i++) {
            hq[i] = nextInt();
        }

        // Adjacent reports can differ by at most 1
        for (int i = 0; i < n - 1; i++) {
            if (Math.abs(hq[i] - hq[i + 1]) > 1) {
                out.println(-1);
                return;
            }
        }

        int wv = 0;

        // A person must clap if neither neighbour has a smaller value
        for (int i = 0; i < n; i++) {
            boolean leftOk = i == 0 || hq[i - 1] >= hq[i];
            boolean rightOk = i == n - 1 || hq[i + 1] >= hq[i];
            if (leftOk && rightOk) {
                wv++;
            }
        }

        out.println(wv);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();

        while (t-- > 0) solve();

        out.flush();
    }
}