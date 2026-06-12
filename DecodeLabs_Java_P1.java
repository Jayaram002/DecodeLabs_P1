import java.util.*;

public class DecodeLabs_Java_P1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalWins = 0;
        char playAgain;

        System.out.println("=================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("=================================");

        do {
            int target = random.nextInt(100) + 1;
            int attempts = 0;

            System.out.print("\nDo you want to enable lives? (Y/N): ");
            char choice = sc.next().charAt(0);

            boolean useLives = (choice == 'Y' || choice == 'y');
            int lives = Integer.MAX_VALUE;

            if (useLives) {
                while (true) {
                    try {
                        System.out.print("Enter number of lives: ");
                        lives = sc.nextInt();

                        if (lives > 0) {
                            break;
                        } else {
                            System.out.println("Lives must be greater than 0.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Enter a number.");
                        sc.next();
                    }
                }
            }

            boolean win = false;

            System.out.println("\nGuess a number between 1 and 100");

            while (lives > 0) {
                int guess;

                try {
                    System.out.print("Enter your guess: ");
                    guess = sc.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.next();
                    continue;
                }

                attempts++;

                if (guess == target) {
                    System.out.println("\n🎉 Congratulations!");
                    System.out.println("You guessed the correct number.");
                    System.out.println("Attempts Taken: " + attempts);

                    totalWins++;
                    win = true;
                    break;
                } else if (guess < target) {
                    System.out.println("📉 Too Low!");
                } else {
                    System.out.println("📈 Too High!");
                }

                if (useLives) {
                    lives--;
                    System.out.println("❤️ Lives Left: " + lives);

                    if (lives == 0) {
                        System.out.println("\n❌ No lives remaining!");
                    }
                }
            }

            if (!win) {
                System.out.println("\n💀 You Lost!");
                System.out.println("The correct number was: " + target);
            }

            System.out.println("\n========== GAME SUMMARY ==========");
            System.out.println("Wins: " + totalWins);
            System.out.println("==================================");

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\nThank you for playing!");
        System.out.println("Program Ended Successfully.");

        sc.close();
    }
}y