package PracticeProblem;

import java.util.Random;

public class SnakeAndLadder {

    private static final int NO_PLAY = 0;
    private static final int LADDER = 1;
    private static final int SNAKE = 2;

    private static final int WINNING_POSITION = 100;

    // UC1: Initialize player position
    private int position = 0;

    private int diceCount=0;//UC4 : Total number of time dice is roled

    public int getPosition() {
        return position;
    }

    // UC2: Roll the dice
    public int rollDice() {

        Random random = new Random();
        return random.nextInt(6) + 1;
    }

    // UC3: Randomly select an option
    public int checkOption() {

        Random random = new Random();
        return random.nextInt(3);
    }

    // UC3 and UC4: Update player position
    public void movePlayer(int dice, int option) {

        switch (option) {

            case NO_PLAY:
                System.out.println("No Play");
                break;

            case LADDER:
                System.out.println("Player got a Ladder");
                if(position+dice<=WINNING_POSITION){//UC5: Check for the exciding the wining position
                    position += dice;
                }
                break;

            case SNAKE:
                System.out.println("Player got a Snake");
                position -= dice;
                break;
        }

        // UC4: Reset negative position to 0
        if (position < 0) {
            position = 0;
            System.out.println("Player restarted from position 0");
        }
    }

    // UC4: Repeat until winning position
    // UC7: Play with two players
    public static void playGame() {

        // UC7: Create two players
        SnakeAndLadder player1 = new SnakeAndLadder();
        SnakeAndLadder player2 = new SnakeAndLadder();

        int currentPlayer = 1;

        System.out.println("Player 1 starting position: " + player1.getPosition());

        System.out.println("Player 2 starting position: " + player2.getPosition());

        while (player1.position < WINNING_POSITION && player2.position < WINNING_POSITION) {

            SnakeAndLadder player;

            // UC7: Select the current player
            if (currentPlayer == 1) {
                player = player1;
            } else {
                player = player2;
            }

            System.out.println("\nPlayer " + currentPlayer + "'s turn");

            int dice = player.rollDice();

            System.out.println("Dice rolled: " + dice);

            player.diceCount++;

            int option = player.checkOption();
            player.movePlayer(dice, option);

            System.out.println("Player " + currentPlayer + " Current Position: " + player.position);

            // UC7: Check if the player won
            if (player.position == WINNING_POSITION) {
                System.out.println("\nPlayer " + currentPlayer + " won the game!");
                break;
            }

            // UC7: Give another turn if player gets a ladder
            if (option == LADDER) {
                System.out.println("Player " + currentPlayer + " gets another turn!");
            } else {
                // UC7: Switch to the other player
                if (currentPlayer == 1) {
                    currentPlayer = 2;
                } else {
                    currentPlayer = 1;
                }
            }
        }

        // UC7: Display results of both players
        System.out.println("\n----- Final Results -----");

        System.out.println("Player 1 Position: " + player1.position);
        System.out.println("Player 2 Position: " + player2.position);

        System.out.println("Player 1 Dice Count: " + player1.diceCount);
        System.out.println("Player 2 Dice Count: " + player2.diceCount);

        System.out.println("Total Dice Count: "
                + (player1.diceCount + player2.diceCount));
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Snake and Ladder Game");

        playGame();
    }
}