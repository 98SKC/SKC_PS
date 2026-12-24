import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int scenario = 1;

        while (true) {
            String line = br.readLine();
            if (line == null) break;

            StringTokenizer st = new StringTokenizer(line);
            int o = Integer.parseInt(st.nextToken()); // 적정 체중
            int w = Integer.parseInt(st.nextToken()); // 실제 체중

            if (o == 0 && w == 0) break;

            boolean isDead = (w <= 0);

            while (true) {
                String actionLine = br.readLine();
                if (actionLine == null) break;

                StringTokenizer actionSt = new StringTokenizer(actionLine);
                String cmd = actionSt.nextToken();
                int n = Integer.parseInt(actionSt.nextToken());

                if (cmd.equals("#") && n == 0) break;

                if (!isDead) {
                    if (cmd.equals("E")) {
                        w -= n;
                    } else if (cmd.equals("F")) {
                        w += n;
                    }

                    if (w <= 0) {
                        isDead = true;
                    }
                }
            }

            String status;
            if (isDead) {
                status = "RIP";
            } else if (w > o * 0.5 && w < o * 2) {
                status = ":-)";
            } else {
                status = ":-(";
            }

            sb.append(scenario).append(' ').append(status).append('\n');
            scenario++;
        }

        System.out.print(sb);
    }
}
