import java.util.Random;
import java.util.Scanner;

public class numberGuessingGame {
    public static void main(String[] args) {
        
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        int guess;
        int attempts = 0;
        boolean is_running = true;
        int lowest_number = 1;
        int highest_number = 101;
        int answer = random.nextInt(lowest_number, highest_number);
        
        while(is_running) {

            System.out.print("Choose a number between " + lowest_number + " and " + highest_number + " : ");
            guess = sc.nextInt();
            attempts += 1;

            if(guess < answer) {
                System.out.println("Too low! Try again!");
            } else if(guess > answer) {
                System.out.println("Too high! Try again!");
            } else {
                System.out.println("CORRECT! The answer was: " + answer);
                System.out.println("Number of guesses: " + attempts);
                is_running = false;
            }
        }
    }
}

