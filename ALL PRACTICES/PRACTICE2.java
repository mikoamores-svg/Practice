import java.util.Random;
import java.util.Scanner;

public class PRACTICE2 {
    public static void main(String[]args ){
        Scanner scanner = new Scanner(System.in);    
        Random rand = new Random();
        int guess = 0;
        int attempts = 0;

        System.out.println("Guess a number between 1 and 10: ");
        int number = rand.nextInt(10) + 1;

        while (guess != number) {
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
                continue; // Skip the rest of the loop
            }

            guess = scanner.nextInt();
            attempts++;

                if (guess < number){
                    System.out.println("Too low");
                }
                else if (guess > number){
                    System.out.println("Too high");
                }
                else{
                    System.out.println("CONGRATS!! " + "\nguess: " + guess + "\nAttempts: " + attempts);
                }
             }
             scanner.close();
        }
    }
