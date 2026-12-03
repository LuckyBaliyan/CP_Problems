import java.io.*;
import java.util.*;

public class ATwinPermutations {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
        return st.nextToken();
    }
    static int nextInt() throws IOException { return Integer.parseInt(next()); }
    static long nextLong() throws IOException { return Long.parseLong(next()); }

    static void solve() throws IOException {

        int n = nextInt();
        long [] arr = new long[n];

        for(int i = 0; i < n; i++)arr[i] = nextLong();

        if(n == 1){
            out.println(arr[0]);
            return;
        }

        for(int i = 0; i < n; i++){
            out.print((n + 1 - arr[i]) + " ");
        }

        out.println();
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}