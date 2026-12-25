package basic_programs;

import java.util.Scanner;

public class VowelConsonant {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an alphabet: ");
        String input = sc.next();

        if (input.length() != 1) {
            System.out.println("Enter a single alphabet.");
            sc.close();
            return;
        }

        char ch = Character.toLowerCase(input.charAt(0));

        if (ch < 'a' || ch > 'z') {
            System.out.println("Invalid alphabet.");
        } else if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println(ch + " is a Vowel.");
        } else {
            System.out.println(ch + " is a Consonant.");
        }

        sc.close();
    }
}