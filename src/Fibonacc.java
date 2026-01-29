import java.util.HashMap;
import java.util.Map;


public class Fibonacc {

    public long fibonaci(int n){

        if (n<=1) {
            return n;
        }

        return fibonaci(n-1) + fibonaci(n-2);
    }

    private Map<Integer, Long> memo = new HashMap<>();

    public long fibonaciTD(int n) {

        if (n <= 1)
            return n;

        if (memo.containsKey(n))
            return memo.get(n);

        long resultado = fibonaciTD(n - 1) + fibonaciTD(n - 2);
        memo.put(n, resultado);

        return resultado;
    }

    public long fibonacBU(int n){

        if (n<=1) {
            return n;
        }
        long[] dp = new long[n + 1];
        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i-1] + dp[i -2];
            
        }

        return dp[n];
    }

    //O(n) Espacio O(1) -Optimo
    public long fibonacOptimo(int n){

        if (n<=1) {
            return n;
        }
        long a=0;
        long b=1;
        long c;

        for (int i = 2; i <= n; i++) {
            c = b + a;
            a = b;
            b = c;
        }


        return b;
    }


}