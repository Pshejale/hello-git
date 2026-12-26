package OOPS.problem4;

import java.util.Random;

public class DeckOfCards {

    private static final String[] SUITS = {
            "Clubs", "Diamonds", "Hearts", "Spades"
    };

    private static final String[] RANKS = {
            "2", "3", "4", "5", "6", "7", "8",
            "9", "10", "Jack", "Queen", "King", "Ace"
    };

    private static final int TOTAL_CARDS = 52;
    private static final int TOTAL_PLAYERS = 4;
    private static final int CARDS_PER_PLAYER = 9;

    // Initialize deck of 52 cards
    public static String[] initializeDeck() {

        String[] deck = new String[TOTAL_CARDS];

        int index = 0;

        for (String suit : SUITS) {

            for (String rank : RANKS) {

                deck[index] = rank + " of " + suit;
                index++;
            }
        }

        return deck;
    }

    // Shuffle cards using Random
    public static void shuffleDeck(String[] deck) {

        Random random = new Random();

        for (int i = deck.length - 1; i > 0; i--) {

            int randomIndex = random.nextInt(i + 1);

            String temp = deck[i];
            deck[i] = deck[randomIndex];
            deck[randomIndex] = temp;
        }
    }

    // Distribute cards using 2D array
    public static String[][] distributeCards(String[] deck) {

        String[][] players =
                new String[TOTAL_PLAYERS][CARDS_PER_PLAYER];

        int index = 0;

        for (int card = 0; card < CARDS_PER_PLAYER; card++) {

            for (int player = 0; player < TOTAL_PLAYERS; player++) {

                players[player][card] = deck[index];
                index++;
            }
        }

        return players;
    }

    // Display cards received by each player
    public static void printCards(String[][] players) {

        for (int i = 0; i < players.length; i++) {

            System.out.println("\nPlayer " + (i + 1));

            for (int j = 0; j < players[i].length; j++) {

                System.out.println(players[i][j]);
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Deck of Cards Program");

        String[] deck = initializeDeck();

        shuffleDeck(deck);

        String[][] players = distributeCards(deck);

        printCards(players);

        System.out.println("\nTotal Cards: " + TOTAL_CARDS);

        System.out.println("Distributed Cards: "
                + TOTAL_PLAYERS * CARDS_PER_PLAYER);

        System.out.println("Remaining Cards: "
                + (TOTAL_CARDS -
                TOTAL_PLAYERS * CARDS_PER_PLAYER));
    }
}