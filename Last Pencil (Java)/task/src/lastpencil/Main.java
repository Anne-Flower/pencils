package lastpencil;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int pencils;

        System.out.println("How many pencils would you like to use:");
        while (true) {
            if (!scanner.hasNextInt()) {
                System.out.println("The number of pencils should be numeric");
                scanner.next();
                continue;
            }
            pencils = scanner.nextInt();
            if (pencils <= 0) {
                System.out.println("The number of pencils should be positive");
                continue;
            }
            break;
        }


        String currentPlayer;
        System.out.println("Who will be the first (John, Jack):");
        while (true) {
            currentPlayer = scanner.next();
            if (currentPlayer.equals("John") || currentPlayer.equals("Jack")) {
                break;
            }
            System.out.println("Choose between 'John' and 'Jack'");
        }
        printPencils(pencils);



        while (true) {
            System.out.println(currentPlayer + (currentPlayer.equals("Jack")  ? "'s turn:": "'s turn!"));
            int taken;
            if (currentPlayer.equals("Jack")) {
                taken = botMove(pencils);
                System.out.println(taken);
            } else {

            while (true) {
                if (!scanner.hasNextInt()) {
                    System.out.println("Possible values: '1', '2' or '3'");
                    scanner.next();
                    continue;
                }
                taken = scanner.nextInt();
                if (taken < 1 || taken > 3) {
                    System.out.println("Possible values: '1', '2' or '3'");
                    continue;
                }
                if (taken > pencils) {
                    System.out.println("Too many pencils were taken");
                    continue;
                }
                break;
            }
            }

            pencils -= taken;

            if (pencils == 0) {
                String winner = currentPlayer.equals("John") ? "Jack" : "John";
                System.out.println(winner + " won!");
                break;
            }

            printPencils(pencils);
            currentPlayer = currentPlayer.equals("John") ? "Jack" : "John";
        }
    }

    private static void printPencils(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print("|");
        }
        System.out.println();
    }

    private static int botMove(int pencils) {
        Random random = new Random();
        if (pencils % 4 == 1) {
            return random.nextInt(3 - 1 + 1) + 1;
        }
         if (pencils % 4 == 2){
            return 1;
        }
         if (pencils % 4 == 3){
            return 2;
        }

            return 3;

    }
}
