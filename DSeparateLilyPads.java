import java.io.*;
import java.util.*;

public class DSeparateLilyPads {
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

    static long nextLong() throws IOException { return Long.parseLong(next()); }

    static void solve() throws IOException {
        int n = nextInt();
        long[] arr = new long[n];

        //--> lets say we have patles x = 1, x = 2, x = 5, x = 6
        //--> i can use a hashMap to store those with frogs and a max denoting lats patel

        //--> later even if i found a new patle say x = 16 the  Map will store it and i can update my max
        //--> so i can't break early

        HashMap<Long, Integer> map = new HashMap<>();

        //using pq to avoid changing max every time it can tell us every time what is our last (max) patle
        PriorityQueue<Long> pq = new PriorityQueue<>();
        long max = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = nextLong();
            if (!map.containsKey(arr[i])) {
                pq.add(arr[i]);
            }
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            max = Math.max(max, arr[i]);
        }

        long ans = 0;

        while (!pq.isEmpty()) {
            long x = pq.poll();

            //ek patle pe ek hi rh ga
            long k = map.get(x) - 1; // extra frogs

            if (k == 0) continue;
            
            //next dividing power of 2
            long p = 1;
            while (x % (p * 2) == 0) {
                p *= 2;
            }

            // last pad and a power of two: finish with the formula
            if (x == max && p == x) {
                ans += k * (k + 1) / 2;
                break;
            }

            ans += k;
            long nxt = x + p;
            
            //adding newly formed patle
            if (!map.containsKey(nxt)) {
                pq.add(nxt);
            }

            map.put(nxt, map.getOrDefault(nxt, 0) + (int) k);
            max = Math.max(max, nxt);
        }

        out.println(ans);
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt();

        while (t-- > 0) solve();

        out.flush();
    }
}