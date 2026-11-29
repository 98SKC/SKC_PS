import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] bridge = new int[n + 1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++) {
            bridge[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        int start = Integer.parseInt(st.nextToken());
        int end = Integer.parseInt(st.nextToken());

        System.out.println(bfs(n, bridge, start, end));
    }

    private static int bfs(int n, int[] bridge, int start, int end) {
        if (start == end) {
            return 0;
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1);
        dist[start] = 0;

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);

        while (!queue.isEmpty()) {
            int cur = queue.poll();
            int step = bridge[cur];

            if (step == 0) {
                continue;
            }

            // 앞쪽 배수 이동
            for (int next = cur + step; next <= n; next += step) {
                if (dist[next] == -1) {
                    dist[next] = dist[cur] + 1;
                    if (next == end) {
                        return dist[next];
                    }
                    queue.offer(next);
                }
            }

            // 뒤쪽 배수 이동
            for (int next = cur - step; next >= 1; next -= step) {
                if (dist[next] == -1) {
                    dist[next] = dist[cur] + 1;
                    if (next == end) {
                        return dist[next];
                    }
                    queue.offer(next);
                }
            }
        }

        return -1;
    }
}
