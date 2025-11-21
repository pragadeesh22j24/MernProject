import java.util.*;

public class SnakeAndLaddersExp {
    public static void main(String[] args) {
        Game game = new Game(2);
        game.start();
    }
}

class Game {
    private Board board;
    private Dice dice;
    private List<Player> players;
    private int currentPlayerIndex;

    public Game(int numPlayers) {
        board = new Board(100);
        dice = new Dice(6);
        players = new ArrayList<>();
        for (int i = 1; i <= numPlayers; i++) {
            players.add(new Player("Player " + i));
        }
        currentPlayerIndex = 0;

        board.addJump(16, 6);
        board.addJump(48, 30);
        board.addJump(62, 19);
        board.addJump(79, 99);
        board.addJump(43, 77);
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            Player current = players.get(currentPlayerIndex);
            System.out.println(current.getName() + " is at " + current.getPosition());
            System.out.println("Press Enter to roll the dice...");
            try {
                scanner.nextLine();
            } catch (Exception e) {
                System.err.println("Error reading input, exiting game.");
                break;
            }

            try {
                int roll = dice.roll();
                System.out.println(current.getName() + " rolled: " + roll);

                int newPos = current.getPosition() + roll;
                if (newPos <= board.getSize()) {
                    int finalPos = board.getDestination(newPos);
                    current.setPosition(finalPos);
                    System.out.println(current.getName() + " moved to " + finalPos);
                    if (finalPos == board.getSize()) {
                        System.out.println(current.getName() + " wins!");
                        break;
                    }
                } else {
                    System.out.println("Roll is too high, you stay at " + current.getPosition());
                }

            } catch (RuntimeException e) {
                System.err.println("Something went wrong: " + e.getMessage());
                e.printStackTrace();
                break;
            }

            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            System.out.println("-----------------------------");
        }

        scanner.close();
    }
}

class Board {
    private int size;
    private Map<Integer, Integer> jumps;

    public Board(int size) {
        this.size = size;
        this.jumps = new HashMap<>();
    }

    public int getSize() {
        return size;
    }

    public void addJump(int from, int to) {
        jumps.put(from, to);
    }

    public int getDestination(int position) {
        return jumps.getOrDefault(position, position);
    }
}

class Player {
    private String name;
    private int position;

    public Player(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int pos) {
        this.position = pos;
    }
}

class Dice {
    private int sides;
    private Random random;

    public Dice(int sides) {
        this.sides = sides;
        this.random = new Random();
    }

    public int roll() {
        return random.nextInt(sides) + 1;
    }
}
