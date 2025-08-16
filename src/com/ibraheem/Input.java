/*
 * Buffer : Buffer is a temporary storage box where input data is kept before your program reads it.
 * Without clearing the buffer → nextLine() grabs leftover junk from the same line.

 * With buffer clearing → nextLine() starts fresh from a new line.
 */

import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Taking integer input
        System.out.print("Enter number: ");
        int num = input.nextInt();
        input.nextLine(); // clear buffer
        System.out.println("You entered number: " + num);

        // Taking single word string input {next()}
        System.out.print("Enter a word: ");
        String word = input.next();
        input.nextLine(); // clear buffer
        System.out.println("You entered word: " + word);

        // Taking full line input {nextLine()}
        System.out.print("Enter a full sentence: ");
        String sentence = input.nextLine();
        System.out.println("You entered sentence: " + sentence);
        input.close();
    }
}