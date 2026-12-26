package OOPS.problem5;

import java.util.Random;

public class DeckOfCardsQueue {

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

    // Initialize deck using Card objects
    public static Card[] initializeDeck() {

        Card[] deck = new Card[TOTAL_CARDS];

        int index = 0;

        for (String suit : SUITS) {

            for (int i = 0; i < RANKS.length; i++) {

                deck[index] = new Card(
                        suit,
                        RANKS[i],
                        i + 2);

                index++;
            }
        }

        return deck;
    }

    // Shuffle deck using Random
    public static void shuffleDeck(Card[] deck) {

        Random random = new Random();

        for (int i = deck.length - 1; i > 0; i--) {

            int randomIndex = random.nextInt(i + 1);

            Card temp = deck[i];

            deck[i] = deck[randomIndex];

            deck[randomIndex] = temp;
        }
    }

    // Create player objects and store them in queue
    public static LinkedQueue<Player> createPlayers() {

        LinkedQueue<Player> players =
                new LinkedQueue<>();

        for (int i = 1; i <= TOTAL_PLAYERS; i++) {

            Player player = new Player("Player " + i);

            players.enqueue(player);
        }

        return players;
    }

    // Distribute cards to players using queue
    public static void distributeCards(
            Card[] deck,
            LinkedQueue<Player> players) {

        int index = 0;

        for (int card = 0; card < CARDS_PER_PLAYER; card++) {

            for (int i = 0; i < TOTAL_PLAYERS; i++) {

                Player player = players.dequeue();

                player.addCard(deck[index]);

                index++;

                players.enqueue(player);
            }
        }
    }

    // Sort cards of each player
    public static void sortPlayerCards(
            LinkedQueue<Player> players) {

        int size = players.size();

        for (int i = 0; i < size; i++) {

            Player player = players.dequeue();

            player.sortCards();

            players.enqueue(player);
        }
    }

    // Display players and their sorted cards
    public static void displayPlayers(
            LinkedQueue<Player> players) {

        int size = players.size();

        for (int i = 0; i < size; i++) {

            Player player = players.dequeue();

            player.displayCards();

            players.enqueue(player);
        }
    }

    public static void main(String[] args) {

        System.out.println(
                "Welcome to Deck of Cards Using Queue");

        Card[] deck = initializeDeck();

        shuffleDeck(deck);

        LinkedQueue<Player> players = createPlayers();

        distributeCards(deck, players);

        sortPlayerCards(players);

        displayPlayers(players);

        System.out.println("\nTotal Players: "
                + players.size());

        System.out.println("Total Distributed Cards: "
                + TOTAL_PLAYERS * CARDS_PER_PLAYER);

        System.out.println("Remaining Cards: "
                + (TOTAL_CARDS -
                TOTAL_PLAYERS * CARDS_PER_PLAYER));
    }
}