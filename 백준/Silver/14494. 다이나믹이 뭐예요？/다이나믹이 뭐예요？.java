import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        long[][] dp = new long[n + 1][m + 1];

        // 첫 번째 열 초기화
        for (int i = 1; i <= n; i++) {
            dp[i][1] = 1;
        }

        // 첫 번째 행 초기화
        for (int j = 1; j <= m; j++) {
            dp[1][j] = 1;
        }

        // 점화식 계산
        for (int i = 2; i <= n; i++) {
            for (int j = 2; j <= m; j++) {
                dp[i][j] = (dp[i - 1][j] + dp[i][j - 1] + dp[i - 1][j - 1]) % MOD;
            }
        }

        System.out.println(dp[n][m]);
    }
}
