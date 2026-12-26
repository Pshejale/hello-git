package PracticeProblem;

import java.util.Random;

public class SnakeAndLadder {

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

    public static void main(String[] args) {

        System.out.println("Welcome to Snake and Ladder Game");
        SnakeAndLadder player = new SnakeAndLadder();
        System.out.println("Player starting position: " + player.getPosition());

        int dice = player.rollDice();
        System.out.println("Dice rolled: " + dice);
    }
}