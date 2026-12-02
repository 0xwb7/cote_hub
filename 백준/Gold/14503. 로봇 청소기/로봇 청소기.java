import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    static int n, m, r, c, d;
    static int[][] arr;

    public static void input() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        arr = new int[n][m];

        st = new StringTokenizer(br.readLine());

        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());
        d = Integer.parseInt(st.nextToken());

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
    }

    private static class Robot {
        private int r;
        private int c;
        private int d;
        private int[][] arr;

        private int cnt = 0;

        private static final int[] dr = {-1, 0, 1, 0};
        private static final int[] dc = {0, 1, 0, -1};

        public Robot(int r, int c, int d, int[][] arr) {
            this.r = r;
            this.c = c;
            this.d = d;
            this.arr = arr;
        }

        private void rotate() {
            d = (d + 3) % 4;
        }

        private boolean canMoveForward() {
            return arr[r + dr[d]][c + dc[d]] == 0;
        }

        private void moveForward() {
            if (canMoveForward()) {
                r += dr[d];
                c += dc[d];
            }
        }

        private boolean canMoveBackward() {
            return arr[r - dr[d]][c - dc[d]] != 1;
        }

        private void moveBackward() {
            if (canMoveBackward()) {
                r -= dr[d];
                c -= dc[d];
            }
        }

        private void clean() {
            if (arr[r][c] == 0) {
                arr[r][c] = 2;
                cnt++;
            }
        }

        private boolean check() {
            for (int i = 0; i < 4; i++) {
                if (arr[r + dr[i]][c + dc[i]] == 0) {
                    return true;
                }
            }

            return false;
        }

        public int run() {
            while (true) {
                clean();

                if (check()) {
                    rotate();
                    moveForward();
                } else {
                    if (canMoveBackward()) {
                        moveBackward();
                    } else {
                        return cnt;
                    }
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        input();

        Robot robot = new Robot(r, c, d, arr);

        System.out.println(robot.run());
    }
}
