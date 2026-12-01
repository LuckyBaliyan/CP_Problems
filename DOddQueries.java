import java.io.*;
import java.util.*;

public class DOddQueries {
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
        int q = nextInt();

        long [] arr = new long[n];
        long [] pre = new long [n];

        for(int i = 0; i < n; i++)arr[i] = nextLong();
        
        pre[0] = arr[0];
        for(int i = 1; i < n; i++)pre[i] += pre[i - 1] + arr[i];

        long total = pre[n - 1];

        while(q-->0){
            int l = nextInt();
            int r = nextInt();
            long k = nextLong();
            
            //0 based idx
            l--;
            r--;

            long rangeSum = pre[r] - (l > 0 ? pre[l - 1] : 0);
            long updatedSum = (r - l + 1) * k;

            if(((total - rangeSum) + updatedSum) % 2 == 1)out.println("YES");
            else out.println("NO");
        }
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}