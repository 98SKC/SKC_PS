
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        String[] input = br.readLine().split(" ");
        int N = Integer.parseInt(input[0]);
        int K = Integer.parseInt(input[1]);

        String map = br.readLine();

        boolean[] dp = new boolean[N];

        // 1번 칸에서 출발
        dp[0] = true;

        for (int i = 1; i < N; i++) {

            // 장애물이 없는 칸만 이동 가능
            if (map.charAt(i) == '_') {

                // 걷기 또는 점프로 도달 가능한지 확인
                if (dp[i - 1] || (i >= K && dp[i - K])) {
                    dp[i] = true;
                }
            }
        }

        // 마지막 칸에 도달할 수 있는지 확인
        System.out.println(dp[N - 1] ? "YES" : "NO");
    }
}
