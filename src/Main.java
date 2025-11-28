import javax.print.attribute.standard.PrinterMakeAndModel;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //java hangman game

        String filePath = "src/words.txt";

        ArrayList<String> words = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                words.add(line.trim());
            }
        }

        catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }

        catch (IOException e) {
            System.out.println("Error opening file!");
        }

        Random rand = new Random();
        String word = words.get(rand.nextInt(words.size()));

        Scanner sc = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<Character>();
        int wrongGuesses = 0;

        for (int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }

        System.out.println("-----------------------------");
        System.out.println("Welcome to Java Hangman Game!");
        System.out.println("-----------------------------");

        System.out.print("Word: ");

        while (wrongGuesses < 6) {

            System.out.print(getHangManArt(wrongGuesses));

            for (char c : wordState) {
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.print("Guess a letter: ");
            char guess = sc.next().toLowerCase().charAt(0);

            if (word.indexOf(guess) >= 0) {
                System.out.println("You guessed the letter " + guess);
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) {
                        wordState.set(i, guess);
                    }
                }
                if(!wordState.contains('_')) {
                    System.out.println(getHangManArt(wrongGuesses));
                    System.out.println("You win!");
                    System.out.println("The word is: " + word);
                    break;
                }
            }
            else {
                wrongGuesses++;
                System.out.println("Wrong guess!\n");
            }

        }
        if (wrongGuesses >= 6) {
            System.out.println(getHangManArt(wrongGuesses));
            System.out.println("Game over!");
            System.out.println("The word was: " + word);
        }

        sc.close();
    }

    static  String getHangManArt(int wrongGuesses) {
        return switch(wrongGuesses) {
            case 0 -> """
                    
                    
                    
                      """;
            case 1 -> """
                       o
                    
                    
                      """;
            case 2 -> """
                       o
                       |
                    
                      """;
            case 3 -> """
                       o
                      /|
                    
                      """;
            case 4 -> """
                       o
                      /|\\
                    
                      """;
            case 5 -> """
                       o
                      /|\\
                      /
                      """;
            case 6 -> """
                       o
                      /|\\
                      / \\
                      """;
            default ->"Something went wrong!";
        };

    }
}
