import java.io.*;
import java.util.*;

public class BDejaVu {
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

        long [] a = new long[n];
        long [] x = new long [q];

        for(int i = 0; i < n; i++)a[i] = nextLong();
        for(int i = 0; i < q; i++)x[i] = nextLong();

        long min_x = Long.MAX_VALUE;

        for(int i = 0; i < q; i++){
            long xi = x[i];
             
            //only a smaller xi then prev can change the array a
            if(min_x <= xi)continue; 

            long pow = (long) Math.pow(2, xi);
            long powSub1 = (long) Math.pow(2, xi - 1);

            for(int j = 0; j < n; j++){
                //add 2^x-1 to arr[j]
                if(a[j] % pow == 0)a[j] += powSub1;
            }
            
            min_x = xi;
        }

        for(long num: a)out.print(num+" ");
        out.println();
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}