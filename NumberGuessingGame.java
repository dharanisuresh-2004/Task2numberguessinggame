package Task2numberguessinggame;

import javax.swing.JOptionPane;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        int rounds = 3; 
        int score = 0;  

        for (int r = 1; r <= rounds; r++) {
            int numberToGuess = random.nextInt(100) + 1; 
            int maxAttempts = 3; 
            int attempts = 0;
            boolean guessed = false;

            JOptionPane.showMessageDialog(null, "Round " + r + ": Guess a number between 1 - 100");

            while (attempts < maxAttempts && !guessed) {
                String input = JOptionPane.showInputDialog("Enter your guess:");
                
                
                if (input == null || input.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter a number!");
                    continue;
                }

                int userGuess;
                try {
                    userGuess = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Enter a valid number.");
                    continue;
                }

                attempts++;

                if (userGuess == numberToGuess) {
                    guessed = true;
                    JOptionPane.showMessageDialog(null, "Correct! You guessed in " + attempts + " attempts.");
                    score += (maxAttempts - attempts + 1) * 10; 
                } else if (userGuess < numberToGuess) {
                    JOptionPane.showMessageDialog(null, "Too Low!");
                } else {
                    JOptionPane.showMessageDialog(null, "Too High!");
                }
            }

            if (!guessed) {
                JOptionPane.showMessageDialog(null, "Out of attempts! The number was: " + numberToGuess);
            }
        }

        JOptionPane.showMessageDialog(null, "Game Over! Your total score: " + score);
    }
}
