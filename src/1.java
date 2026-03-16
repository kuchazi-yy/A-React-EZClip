import java.io.*;

public class Main {
    static final long MOD = 998244353;

    public static void main(String[] args) throws IOException {
        // 使用 BufferedReader 和 StreamTokenizer 替代手写的超长快读类，代码更简洁但速度依然很快
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);

        in.nextToken();
        int t = (int) in.nval;
        while (t-- > 0) {
            in.nextToken();
            long n = (long) in.nval;
            out.println(fib(n + 1));
        }
        out.flush();
    }

    // 矩阵快速幂核心逻辑
    static long fib(long n) {
        long[][] res = {{1, 0}, {0, 1}};
        long[][] a = {{1, 1}, {1, 0}};
        while (n > 0) {
            if ((n & 1) == 1) res = mul(res, a);
            a = mul(a, a);
            n >>= 1;
        }
        return res[0][0];
    }

    // 2x2 矩阵乘法
    static long[][] mul(long[][] a, long[][] b) {
        long[][] c = new long[2][2];
        for (int i = 0; i < 2; i++) {
            for (int k = 0; k < 2; k++) {
                for (int j = 0; j < 2; j++) {
                    c[i][j] = (c[i][j] + a[i][k] * b[k][j]) % MOD;
                }
            }
        }
        return c;
    }
}
