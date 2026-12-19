package RockPaperScissors;

import java.util.*;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String move = input.nextLine();
        String counter = "rock";
        if (move.equals("rock")) counter = "paper";
        if (move.equals("paper")) counter = "scissors";
        System.out.println("Sorry, but the computer chose " + counter);
    }
}
