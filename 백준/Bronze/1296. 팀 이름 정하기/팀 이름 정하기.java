import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String yeondu = br.readLine().trim();
        int n = Integer.parseInt(br.readLine().trim());

        String bestTeam = "";
        int bestScore = -1; // 모든 팀 확률이 0일 때도 사전순 첫 팀을 고르기 위해 -1로 시작

        for (int i = 0; i < n; i++) {
            String team = br.readLine().trim();
            int score = calcScore(yeondu + team);

            if (score > bestScore || (score == bestScore && team.compareTo(bestTeam) < 0)) {
                bestScore = score;
                bestTeam = team;
            }
        }

        System.out.println(bestTeam);
    }

    private static int calcScore(String combined) {
        int l = 0, o = 0, v = 0, e = 0;

        for (int i = 0; i < combined.length(); i++) {
            char c = combined.charAt(i);
            if (c == 'L') l++;
            else if (c == 'O') o++;
            else if (c == 'V') v++;
            else if (c == 'E') e++;
        }

        long product = (long) (l + o) * (l + v) * (l + e)
                * (o + v) * (o + e) * (v + e);

        return (int) (product % 100);
    }
}
