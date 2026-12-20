import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while (true) {
            String num = br.readLine();
            if (num == null || num.equals("0")) {
                break;
            }

            // 좌우 경계 여백(1 + 1) + 숫자 사이 여백((길이 - 1) * 1) = 길이 + 1
            int width = num.length() + 1;

            for (int i = 0; i < num.length(); i++) {
                char c = num.charAt(i);
                if (c == '1') {
                    width += 2;
                } else if (c == '0') {
                    width += 4;
                } else {
                    width += 3;
                }
            }

            sb.append(width).append('\n');
        }

        System.out.print(sb);
    }
}
