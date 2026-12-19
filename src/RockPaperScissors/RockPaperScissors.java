package RockPaperScissors;

import java.util.*;

public class RockPaperScissors {
    private static final List<String> CLASSIC = Arrays.asList("rock", "paper", "scissors");
    private static final Random RANDOM = new Random();

    static int play(List<String> options, String move) {
        String computer = options.get(RANDOM.nextInt(options.size()));
        int distance = Math.floorMod(options.indexOf(computer) - options.indexOf(move), options.size());
        if (distance == 0) {
            System.out.println("There is a draw (" + move + ")");
            return 50;
        }
        if (distance <= options.size() / 2) {
            System.out.println("Sorry, but the computer chose " + computer);
            return 0;
        }
        System.out.println("Well done. The computer chose " + computer + " and failed");
        return 100;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (input.hasNextLine()) {
            String move = input.nextLine().trim();
            if (move.equals("!exit")) {
                System.out.println("Bye!");
                break;
            } else if (CLASSIC.contains(move)) {
                play(CLASSIC, move);
            } else {
                System.out.println("Invalid input");
            }
        }
    }
}
