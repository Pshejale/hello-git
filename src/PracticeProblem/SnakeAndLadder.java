package PracticeProblem;

public class SnakeAndLadder {

    // UC1: Initialize player position
    private int position = 0;

    public int getPosition() {
        return position;
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Snake and Ladder Game");

        SnakeAndLadder player = new SnakeAndLadder();

        System.out.println("Player starting position: " + player.getPosition());
    }
}