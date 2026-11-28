import java.io.*;
import java.util.*;

public class EBlush {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
        return st.nextToken();
    }
    static int nextInt() throws IOException { return Integer.parseInt(next()); }
    static long nextLong() throws IOException { return Long.parseLong(next()); }

    public static boolean check(long mid, long k, long a, long x){
        //divide the segement by k greedly because every k will cause a new segment start for Aubrey
        long m = mid % k; //rem part of segment
        long q = mid / k; // eqviavalent parts

        return (k - m) * (1L << q) + m * (1L << (q + 1)) - k  < a + mid * x;
    }

    static void solve() throws IOException {
        long a = nextLong();
        long x = nextLong();
        long k = nextLong();

        //sunny --> starts on a 
        //limit --> 30 * ( K + 1)
        //max sunny pos ??


        //sunny check to stay ahead:-
        // k > 0 && posS + x > posA + v


        //v--> 2 * v case of k not used
        //v--> 2 case of k used

        //since max possible dis of sunny can be (30 * ( k + 1))* x
        //then assume n be any random point where we can check wether n * x > Aubrey dist

        //since n is a possible segment on line of ranage 1 --> 30 * (k + 1) we can use binary Serach on this raneg
        //if lets say n == 35 and if n * x  > dist Aubrey then all n <= 35 should follow this 

        long l = 1;
        k++;
        long r = 30 * k;

        while(l < r){
            long mid = (l + r + 1) >> 1; //use upper mid point 

            if(check(mid, k, a, x)){
                l = mid;
            }
            else r = mid - 1;
        }

        out.println(a + (l * x)); //total distance possible start + ans * x
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}