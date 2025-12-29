import java.util.Scanner;
import java.util.Random;

public class GuessGame {

    public void start(){

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("_______________________________________");
        System.out.println("!!Welcome to Guess the NUMBER GAME!!");
        System.out.println("_______________________________________");
        System.out.println("\nChoose LEVEL:");
        System.out.println("\n1 - LEVEL 1 (range: 1-100, time: 30 second)");
        System.out.println("2 - LEVEL 2 (range: 1-1000, time: 60 seconds)");
        System.out.println("\nYour Choice:");

        int input = scanner.nextInt();

        int targetNum;
        long timeLimit;

        if (input == 1){
            targetNum = random.nextInt(100)+1;
            timeLimit = 30000;
            System.out.println("\n->LEVEL 1 Selected.\n->Your time started.");
        } else if (input == 2) {
            targetNum = random.nextInt(1000)+1;
            timeLimit = 60000;
            System.out.println("\n->LEVEL 2 Selected. \n->Your time started.");
        }else {
            System.out.println("Invalid Input.");
            return;
        }

        long startTime = System.currentTimeMillis();
        boolean correctAnswer= false;

        while (true){
            long passedTime = System.currentTimeMillis() - startTime;
            long remainingTime = timeLimit - passedTime;

            if (remainingTime <= 0){
                System.out.println("Time Up!!\n\n Game Over");
                break;
            }

            System.out.println("_________________________");
            System.out.println("Remaining Time: " + (remainingTime / 1000) + "seconds!");
            System.out.println("Your Guess: ");

            int guess = scanner.nextInt();

            passedTime = System.currentTimeMillis() - startTime;
            if (passedTime > timeLimit){
                System.out.println("\nTime's Up while you writing. Game Over!");
                break;
            }

            if (guess == targetNum){
                System.out.println("Well Done. Your guess is correct!");
                System.out.println("Total Time:" + (passedTime/1000) + "second!");
                correctAnswer = true;
                break;
            } else if (guess < targetNum) {
                System.out.println("Choose BIGGER number!");
            }else{
                System.out.println("Choose SMALLER number!");
            }
        }

        if (!correctAnswer){
            System.out.println("Target Number: " + targetNum);
        }
    }
}
