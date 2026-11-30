import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

public class Main {

    static class Player {
        int level;
        String name;

        public Player(int level, String name) {
            this.level = level;
            this.name = name;
        }
    }

    static class Room {
        int firstLevel;
        int maxPlayer;

        List<Player> players = new ArrayList<>();

        public Room(Player player, int maxPlayer) {
            this.firstLevel = player.level;
            this.maxPlayer = maxPlayer;
            this.players.add(player);
        }

        boolean enterRoom(Player player) {
            if (Math.abs(firstLevel - player.level) > 10 || this.players.size() >= maxPlayer) {
                return false;
            }

            return true;
        }

        boolean isFull() {
            return players.size() == maxPlayer;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int p = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        List<Room> rooms = new ArrayList<>();

        for (int i = 0; i < p; i++) {
            st = new StringTokenizer(br.readLine());

            int level = Integer.parseInt(st.nextToken());
            String name = st.nextToken();

            Player player = new Player(level, name);

            boolean entered = false;
            for (Room r : rooms) {
                if (r.enterRoom(player)) {
                    r.players.add(player);
                    entered = true;
                    break;
                }
            }

            if (!entered) {
                rooms.add(new Room(player, m));
            }
        }

        for (Room r : rooms) {
            if (r.isFull()) {
                System.out.println("Started!");
            } else {
                System.out.println("Waiting!");
            }

            r.players.sort(Comparator.comparing(player -> player.name));

            for (Player player : r.players) {
                System.out.println(player.level + " " + player.name);
            }
        }
    }
}
