import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String n = br.readLine().trim();
        int len = n.length();

        for (int i = 1; i < len; i++) {
            long left = 1;
            long right = 1;

            for (int j = 0; j < i; j++) {
                left *= n.charAt(j) - '0';
            }
            for (int j = i; j < len; j++) {
                right *= n.charAt(j) - '0';
            }

            if (left == right) {
                System.out.println("YES");
                return;
            }
        }

        System.out.println("NO");
    }
}
