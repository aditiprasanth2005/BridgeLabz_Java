package javaString.Level_2;

import java.util.Scanner;

/*
 * Question 9 - Rock Paper Scissors
 * Input: Number of games and player's choice
 * Output: Game results, player wins, computer wins and winning percentages
 * Hint => Generate computer choices using Math.random(), determine winners
 *         and display game statistics in a tabular format.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class RockPaperScissors {

    // Method to generate a random computer choice
    static String getComputerChoice() {

        int choice = (int) (Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }

    // Method to determine the winner of each game
    static String findWinner(String player, String computer) {

        if (player.equals(computer)) {
            return "Draw";
        }

        if ((player.equals("Rock") && computer.equals("Scissors"))
                || (player.equals("Paper") && computer.equals("Rock"))
                || (player.equals("Scissors") && computer.equals("Paper"))) {
            return "Player";
        }

        return "Computer";
    }

    // Method to calculate player and computer win statistics
    static String[][] calculateStatistics(int playerWins, int computerWins,
                                          int totalGames) {

        String[][] statistics = new String[2][2];

        double playerPercentage = (playerWins * 100.0) / totalGames;
        double computerPercentage = (computerWins * 100.0) / totalGames;

        statistics[0][0] = String.valueOf(playerWins);
        statistics[0][1] = String.format("%.2f", playerPercentage);

        statistics[1][0] = String.valueOf(computerWins);
        statistics[1][1] = String.format("%.2f", computerPercentage);

        return statistics;
    }

    // Method to display game results and final statistics
    static void displayResults(String[][] games, String[][] statistics) {

        System.out.println("\nGame\tPlayer\t\tComputer\tWinner");

        for (int i = 0; i < games.length; i++) {
            System.out.println((i + 1) + "\t" + games[i][0] + "\t\t"
                    + games[i][1] + "\t\t" + games[i][2]);
        }

        System.out.println("\nPlayer Wins: " + statistics[0][0]);
        System.out.println("Player Winning Percentage: " + statistics[0][1] + "%");

        System.out.println("Computer Wins: " + statistics[1][0]);
        System.out.println("Computer Winning Percentage: " + statistics[1][1] + "%");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int totalGames = sc.nextInt();

        if (totalGames <= 0) {
            System.out.println("Invalid number of games.");
            sc.close();
            return;
        }

        String[][] games = new String[totalGames][3];

        int playerWins = 0;
        int computerWins = 0;

        // Play each game and store the choices and winner
        for (int i = 0; i < totalGames; i++) {

            System.out.print("Enter Rock, Paper or Scissors: ");
            String player = sc.next();

            player = player.substring(0, 1).toUpperCase()
                    + player.substring(1).toLowerCase();

            if (!player.equals("Rock") && !player.equals("Paper")
                    && !player.equals("Scissors")) {
                System.out.println("Invalid choice. Try again.");
                i--;
                continue;
            }

            String computer = getComputerChoice();
            String winner = findWinner(player, computer);

            games[i][0] = player;
            games[i][1] = computer;
            games[i][2] = winner;

            if (winner.equals("Player")) {
                playerWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            }
        }

        // Calculate and display final game statistics
        String[][] statistics = calculateStatistics(
                playerWins, computerWins, totalGames);

        displayResults(games, statistics);

        sc.close();
    }
}