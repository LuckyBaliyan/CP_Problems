
import java.io.*;
import java.util.*;

public class AExtremelyRound {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
        return st.nextToken();
    }
    static int nextInt() throws IOException { return Integer.parseInt(next()); }
    static long nextLong() throws IOException { return Long.parseLong(next()); }

    static boolean check(long x){
        int cntZeros = 0;
        int cntDigits = 0;

        while(x > 0){
            if(x % 10 == 0)cntZeros++;

            cntDigits++;

            x /= 10;
        }
        
        //if the cnt of non-zero digits is 1 less than all digits cnt
        return cntDigits - 1 == cntZeros;
    }

    static void solve() throws IOException {
        long n = nextLong();

        //-> 1 -> 10 --> 10
        //-> 11 ---> 20 --> 1
        //-> 1 --> 100 --> 19

        //-> 101 ---> 200 --> 1
        // --> 101 ---> 1000 --> 9
        // --> 1 --> 1000 --> 19 + 9 ==> 28

        //--> 1000 --> 10000 ==> 9
        //--> 1 --> 10000 ==> 28 + 9 ==> 37

        //so we can traverse over our lim to check maybe 

        //precompute the possible round digits
        Set<Long> roundNums = new HashSet<>();

        for(long i = 1; i <= 9; i++){
            long num = i;

            while(num <= 999999999){
                if(check(num)) roundNums.add(num);

                if(num > 999999999 / 10) break;

                num *= 10;
            }
        }

        //check the such (x) number of such nums in the given range 1 <= x <= n
        int x = 0;

        for(long num : roundNums){
            if(num <= n) x++;
        }

        out.println(x);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}
