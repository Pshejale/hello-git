package OOPS.problem5;

public class Card {

    private final String suit;
    private final String rank;
    private final int rankValue;

    // Initialize card details
    public Card(String suit,
                String rank,
                int rankValue) {

        this.suit = suit;
        this.rank = rank;
        this.rankValue = rankValue;
    }

    public String getSuit() {
        return suit;
    }

    public String getRank() {
        return rank;
    }

    public int getRankValue() {
        return rankValue;
    }

    // Display card information
    @Override
    public String toString() {

        return rank + " of " + suit;
    }
}