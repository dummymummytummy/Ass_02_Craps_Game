import java.util.Random;
import java.util.Scanner;

public class Ass_02_Craps {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int die1 = rand.nextInt(6) + 1;
        int die2 = rand.nextInt(6) + 1;
        int sum = die1 + die2;
        int point = 0;
        int die1New = rand.nextInt(6) + 1;
        int die2New = rand.nextInt(6) + 1;
        int newSum = die1New + die2New;
        String answer= "";
        boolean rolling = false;
        boolean playAgain = true;

        System.out.println("🎲 Welcome to the Craps Game Simulation 🎲");

        while (playAgain) {
            System.out.print("\nPress ENTER to roll the dice...");
            input.nextLine(); // Wait for user to press enter
            System.out.println("\nYou rolled: " + die1 + " + " + die2 + " = " + sum);

            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("💀 You crapped out! You lose.");

            } else if (sum == 7 || sum == 11) {
                System.out.println("🎉 You rolled a natural! You win!");

            } else {
                point = sum;
                System.out.println("🎯 The point is set to " + point);
               rolling = true;

                while (rolling) {
                    System.out.print("\nPress ENTER to roll again...");
                    input.nextLine();
                    System.out.println("You rolled: " + die1New + " + " + die2New + " = " + newSum);

                    if (newSum == point) {
                        System.out.println("🏆 You made your point! You win!");
                        rolling = false;
                    } else if (newSum == 7) {
                        System.out.println("💀 You rolled a 7. You lose!");
                        rolling = false;
                    } else {
                        System.out.println("👉 Trying for point (" + point + ")...");
                    }
                }
            }
            System.out.print("Do you want to play again? (Y/N): ");
            answer = input.nextLine();
            answer = answer.toUpperCase();
            if (answer.equals("Y")) {
                System.out.println("Starting a new game...");
                playAgain = true; // continue the loop
            } else {
                System.out.println("Thanks for playing!");
                playAgain = false;

            }
        }

        input.close();
    }
}
