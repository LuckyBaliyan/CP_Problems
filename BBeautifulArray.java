import java.io.*;
import java.util.*;

public class BBeautifulArray {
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
        long k = nextLong();
        long b = nextLong();
        long s = nextLong();

        // --> sum can be vary in a range for a same beauty 
        //-->  0 / k + 0 / k  + sumNum / k = b
        //--> greedly here our beauty is k * b / k i.e 0 + b = b 
        //--> som minSum == k * b from here

        //--> at max we can keep adding (k - 1) num so that round off will not chnage things and beauty is same 
        //--> (k - 1) / k + (k - 1) / k + (k - 1) + k * b / k = b (same)
        //---> but maxSum = k * b + (k - 1) * n

        //base case if sum not falls in the range [k* b --> n * (k - 1) + k * b]
        if(s < k * b || s > (k * b) + n * (k - 1)){
            out.println(-1);
            return;
        }
        
        long [] arr = new long [n];

        //try with the minSum possible
        arr[0] = k * b;

        //--> [k*b, 0, 0, 0, ..]
        long remSum = s - (k * b);

        //now try to fill the rem sum in the array
        for(int i = 0; i < n; i++){
            if(remSum <= 0)break;

            arr[i] += Math.min(k - 1, remSum);
            remSum -= Math.min(k - 1, remSum);
        }

        for(long num: arr)out.print(num+" ");

        out.println();
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}