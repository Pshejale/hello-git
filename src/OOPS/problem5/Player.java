package OOPS.problem5;

public class Player {

    private final String playerName;

    // Maintain cards using custom linked queue
    private final LinkedQueue<Card> cards =
            new LinkedQueue<>();

    // Initialize player
    public Player(String playerName) {

        this.playerName = playerName;
    }

    public String getPlayerName() {

        return playerName;
    }

    // Add a card to the player's queue
    public void addCard(Card card) {

        cards.enqueue(card);
    }

    // Sort cards according to their rank
    public void sortCards() {

        int size = cards.size();

        Card[] cardArray = new Card[size];

        // Transfer cards from queue to array
        for (int i = 0; i < size; i++) {

            cardArray[i] = cards.dequeue();
        }

        // Sort cards using Bubble Sort
        for (int i = 0; i < size - 1; i++) {

            for (int j = 0; j < size - i - 1; j++) {

                if (cardArray[j].getRankValue() >
                        cardArray[j + 1].getRankValue()) {

                    Card temp = cardArray[j];

                    cardArray[j] = cardArray[j + 1];

                    cardArray[j + 1] = temp;
                }
            }
        }

        // Add sorted cards back to the queue
        for (Card card : cardArray) {

            cards.enqueue(card);
        }
    }

    // Display all cards received by the player
    public void displayCards() {

        System.out.println("\n" + playerName);

        System.out.println("Number of Cards: "
                + cards.size());

        cards.display();
    }
}