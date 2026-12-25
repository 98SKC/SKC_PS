import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        char[] king = st.nextToken().toCharArray();
        char[] stone = st.nextToken().toCharArray();
        int n = Integer.parseInt(st.nextToken());

        for (int i = 0; i < n; i++) {
            String cmd = br.readLine();
            int dx = 0; // 열('A'~'H') 변화량
            int dy = 0; // 행('1'~'8') 변화량

            switch (cmd) {
                case "R":  dx = 1;  break;
                case "L":  dx = -1; break;
                case "B":  dy = -1; break;
                case "T":  dy = 1;  break;
                case "RT": dx = 1;  dy = 1;  break;
                case "LT": dx = -1; dy = 1;  break;
                case "RB": dx = 1;  dy = -1; break;
                case "LB": dx = -1; dy = -1; break;
            }

            char nextKingX = (char) (king[0] + dx);
            char nextKingY = (char) (king[1] + dy);

            // 킹이 체스판을 벗어나면 무시
            if (isOut(nextKingX, nextKingY)) {
                continue;
            }

            // 킹이 이동할 위치에 돌이 있는 경우
            if (nextKingX == stone[0] && nextKingY == stone[1]) {
                char nextStoneX = (char) (stone[0] + dx);
                char nextStoneY = (char) (stone[1] + dy);

                // 돌이 체스판을 벗어나면 킹과 돌 모두 이동하지 않음
                if (isOut(nextStoneX, nextStoneY)) {
                    continue;
                }

                stone[0] = nextStoneX;
                stone[1] = nextStoneY;
            }

            king[0] = nextKingX;
            king[1] = nextKingY;
        }

        System.out.println(new String(king));
        System.out.println(new String(stone));
    }

    private static boolean isOut(char x, char y) {
        return x < 'A' || x > 'H' || y < '1' || y > '8';
    }
}
