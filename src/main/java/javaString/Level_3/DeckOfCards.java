package javaString.Level_3;

import java.util.Scanner;

/*
 * Question 10 - Deck of Cards
 * Input: Number of players
 * Output: Shuffled deck distributed equally among players
 * Hint => Create a deck using suits and ranks, shuffle using random
 *         swapping and distribute cards using a 2D array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class DeckOfCards {

    // Method to initialize the deck using suits and ranks
    static String[] initializeDeck() {

        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};

        String[] ranks = {"2", "3", "4", "5", "6", "7", "8",
                "9", "10", "Jack", "Queen", "King", "Ace"};

        String[] deck = new String[suits.length * ranks.length];

        int index = 0;

        // Combine every rank with each suit to create all cards
        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {
                deck[index] = ranks[j] + " of " + suits[i];
                index++;
            }
        }

        return deck;
    }

    // Method to shuffle the deck using random swapping
    static String[] shuffleDeck(String[] deck) {

        int n = deck.length;

        for (int i = 0; i < n; i++) {

            // Generate a random position from the remaining deck
            int randomCardNumber = i + (int) (Math.random() * (n - i));

            // Swap the current card with the randomly selected card
            String temp = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temp;
        }

        return deck;
    }

    // Method to distribute cards equally among players
    static String[][] distributeCards(String[] deck, int players) {

        if (players <= 0 || deck.length % players != 0) {
            return null;
        }

        int cardsPerPlayer = deck.length / players;

        String[][] playerCards = new String[players][cardsPerPlayer];

        int index = 0;

        // Distribute cards one by one to each player
        for (int i = 0; i < players; i++) {
            for (int j = 0; j < cardsPerPlayer; j++) {
                playerCards[i][j] = deck[index];
                index++;
            }
        }

        return playerCards;
    }

    // Method to display the cards distributed to every player
    static void displayPlayers(String[][] playerCards) {

        for (int i = 0; i < playerCards.length; i++) {

            System.out.println("\nPlayer " + (i + 1) + ":");

            for (int j = 0; j < playerCards[i].length; j++) {
                System.out.println(playerCards[i][j]);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of players: ");
        int players = sc.nextInt();

        String[] deck = initializeDeck();

        // Shuffle the complete deck before distributing cards
        deck = shuffleDeck(deck);

        String[][] playerCards = distributeCards(deck, players);

        if (playerCards == null) {
            System.out.println("Cards cannot be distributed equally.");
        } else {
            // Display all cards received by each player
            displayPlayers(playerCards);
        }

        sc.close();
    }
}