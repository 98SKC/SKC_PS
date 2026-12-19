import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    private static final long MOD = 1_000_000_007L;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        List<List<Integer>> graph = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        dist[1] = 0;
        queue.offer(1);

        int[] depthCount = new int[n];
        int maxDepth = 0;

        while (!queue.isEmpty()) {
            int cur = queue.poll();
            int curDist = dist[cur];
            depthCount[curDist]++;
            if (curDist > maxDepth) {
                maxDepth = curDist;
            }

            for (int next : graph.get(cur)) {
                if (dist[next] == -1) {
                    dist[next] = curDist + 1;
                    queue.offer(next);
                }
            }
        }

        long answer = 1L;
        for (int d = 0; d <= maxDepth; d++) {
            answer = (answer * (depthCount[d] + 1L)) % MOD;
        }

        answer = (answer - 1 + MOD) % MOD;
        System.out.println(answer);
    }
}
