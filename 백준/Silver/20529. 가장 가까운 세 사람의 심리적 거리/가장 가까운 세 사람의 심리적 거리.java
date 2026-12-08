import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    private static final int LENGTH = 4;
    private static final int MAX_SIZE = 32;

    private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    private static class MBTI {

        private final String type;

        public MBTI(String type) {
            this.type = type;
        }

        public int distanceTo(MBTI mbti) {
            int distance = 0;

            for (int i = 0; i < LENGTH; i++) {
                if (this.type.charAt(i) != mbti.type.charAt(i)) {
                    distance++;
                }
            }

            return distance;
        }
    }

    private static MBTI[] input() throws IOException {
        int n = Integer.parseInt(br.readLine());

        MBTI[] students = new MBTI[n];

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            students[i] = new MBTI(st.nextToken());
        }

        return students;
    }

    private static int calcDistance(MBTI a, MBTI b, MBTI c) {
        return a.distanceTo(b) + b.distanceTo(c) + c.distanceTo(a);
    }

    private static int findMinDistance(MBTI[] students) {
        int n = students.length;

        if (n > MAX_SIZE) {
            return 0;
        }

        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    int distance = calcDistance(students[i], students[j], students[k]);
                    min = Math.min(min, distance);
                }
            }
        }

        return min;
    }

    private static void run() throws IOException {
        int t = Integer.parseInt(br.readLine());

        for (int i = 0; i < t; i++) {
            MBTI[] students = input();
            
            System.out.println(findMinDistance(students));
        }
    }

    public static void main(String[] args) throws IOException {
        run();
    }
}
