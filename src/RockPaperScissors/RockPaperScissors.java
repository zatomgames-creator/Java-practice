package RockPaperScissors;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

interface RatingSource {
    int load(String name);
}

class FileRatingSource implements RatingSource {
    public int load(String name) {
        try (Scanner file = new Scanner(new File("rating.txt"), "UTF-8")) {
            while (file.hasNextLine()) {
                String[] row = file.nextLine().trim().split("\\s+");
                if (row.length == 2 && row[0].equals(name)) {
                    return Integer.parseInt(row[1]);
                }
            }
        } catch (FileNotFoundException | NumberFormatException ignored) {
            // Start at zero if no valid rating is available.
        }
        return 0;
    }
}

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
        System.out.print("Enter your name: ");
        if (!input.hasNextLine()) return;
        String name = input.nextLine().trim();
        System.out.println("Hello, " + name);
        RatingSource ratings = new FileRatingSource();
        int score = ratings.load(name);
        while (input.hasNextLine()) {
            String move = input.nextLine().trim();
            if (move.equals("!exit")) {
                System.out.println("Bye!");
                break;
            } else if (move.equals("!rating")) {
                System.out.println("Your rating: " + score);
            } else if (CLASSIC.contains(move)) {
                score += play(CLASSIC, move);
            } else {
                System.out.println("Invalid input");
            }
        }
    }
}
