package PracticeProblem;

import java.util.Random;

public class SnakeAndLadder {

    private static final int NO_PLAY = 0;
    private static final int LADDER = 1;
    private static final int SNAKE = 2;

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

    //UC3:select the random option
    public int checkOption() {

        Random random = new Random();
        return random.nextInt(3);
    }

    // UC3: Update player position
    public void movePlayer(int dice, int option) {

        switch (option) {

            case NO_PLAY:
                System.out.println("No Play");
                break;

            case LADDER:
                System.out.println("Player got a Ladder");
                position += dice;
                break;

            case SNAKE:
                System.out.println("Player got a Snake");
                position -= dice;
                break;
        }
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Snake and Ladder Game");
        SnakeAndLadder player = new SnakeAndLadder();
        System.out.println("Player starting position: " + player.getPosition());

        int dice = player.rollDice();
        System.out.println("Dice rolled: " + dice);

        int option = player.checkOption();

        player.movePlayer(dice, option);

        System.out.println("Current player position: " + player.getPosition());
    }
}