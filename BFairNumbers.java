import java.io.*;
import java.util.*;

public class BFairNumbers {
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
        long n = nextLong();
        
        //basic cases til 12 all numbers are fair
        if(n <= 12){
            out.println(n);
            return;
        }

        long len = 0;
        long copy = n;
        long first = -1;
        
        //compute the length of given num to find search range
        while(copy > 0){
            long dig = copy % 10;
            if(copy / 10 == 0)first = dig;

            copy /= 10;
            len++;
        }

        long mult = 1;
        for(long i = 1; i < len; i++)mult *= 10;
         
        //my intution if no number is fair after 282 then the next obvious fair is 3000
        //--> i,e range [282 --> 3000]
        //first + 1 to avoid overflow of case 10^18
        long range = (first + 1) * mult;
        
        //range : --> O(10^3)
        for(long i = n; i <= range; i++){
            long num = i;
            
            //:--> O(long10(num))
            while(num > 0){
                long dig = num % 10;

                if(dig != 0 && i % dig != 0)break;

                num /= 10;
            }
          
            if(num <= 0){
                out.println(i);
                return;
            }
        }

        out.println(range);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) solve();
        out.flush();
    }
}