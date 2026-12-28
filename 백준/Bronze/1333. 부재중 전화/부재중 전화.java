import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int l = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        int totalTime = n * l + (n - 1) * 5;
        boolean[] isPlaying = new boolean[totalTime];

        int idx = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < l; j++) {
                isPlaying[idx++] = true;
            }
            if (i < n - 1) {
                idx += 5; // 곡 사이 5초 무음 구간
            }
        }

        int bell = 0;
        while (bell < totalTime) {
            if (!isPlaying[bell]) {
                System.out.println(bell);
                return;
            }
            bell += d;
        }

        System.out.println(bell);
    }
}
