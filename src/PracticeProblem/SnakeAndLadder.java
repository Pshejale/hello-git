package PracticeProblem;

import java.util.Random;

public class SnakeAndLadder {

    private static final int NO_PLAY = 0;
    private static final int LADDER = 1;
    private static final int SNAKE = 2;

    private static final int WINNING_POSITION = 100;

    // UC1: Initialize player position
    private int position = 0;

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
    public void playGame() {
        int diceCount=0;//UC4 : Total number of time dice is roled
        while (position < WINNING_POSITION) {

            int dice = rollDice();

            System.out.println("\nDice rolled: " + dice);
            diceCount++;
            int option = checkOption();
            movePlayer(dice, option);
            System.out.println("Current Position: " + position);
        }
        System.out.println("\nTotal DiceCount:"+diceCount);
        System.out.println("Player won the game!");
        System.out.println("Final position: " + position);
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Snake and Ladder Game");

        SnakeAndLadder player = new SnakeAndLadder();

        System.out.println("Player starting position: "
                + player.getPosition());

        player.playGame();
    }
}