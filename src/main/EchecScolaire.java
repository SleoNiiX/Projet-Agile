package main;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class EchecScolaire {
    static Scanner sc = new Scanner(System.in);

    public static void showMainMenu() {
        printFile("res/ascii/logo.txt");
        System.out.println("\n\n");
        System.out.println("1. Jouer");
        System.out.println("2. Règles");
        System.out.println("3. Quitter");
        int input = getChoice(1, 3);
        clearScreen();
        switch (input) {
            case 1:
                clearScreen();
                selectMode();
                break;
            case 2:
                clearScreen();
                seeRules();
                break;
            case 3:
                break;
        }
    }

    public static int getChoice(int min, int max) {
        int input = -1;
        while (true) {
            try {
                input = Integer.parseInt(sc.nextLine());
                if (input >= min && input <= max)
                    break;
            } catch (NumberFormatException e) {
                System.out.println("Entre un nombre entre " + min + " et " + max);
            }
        }
        return input;
    }

    public static void printFile(String path) {
        try {
            Scanner sc = new Scanner(new File(path));
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
        } catch (IOException ioe) {
            System.out.println("File do not exists");
        }
    }

    public static void selectMode() {
        System.out.println("\nSélectionne le mode de jeu :");
        System.out.println("1. Solo vs IA");
        System.out.println("2. Multijoueur");
        System.out.println("3. J1 vs J2");
        System.out.println("4. Retour"); // Si veut consulter les règles sans quitter le jeu completement

        int mode = getChoice(1, 4);

        clearScreen();

        switch (mode) {
            case 1 -> {
                System.out.println("Mode choisi : Vs IA");
                Echiquier test = new Echiquier();
                test.pieces = new Piece[8][8];
                System.out.println(test.toString());
            }
            case 2 -> {
                System.out.println("Mode choisi : Multijoueur");
                Echiquier test = new Echiquier();
                test.pieces = new Piece[8][8];
                System.out.println(test.toString());
            }
            case 3 -> {
                System.out.println("Mode choisi : J1 vs J2");
                Echiquier test = new Echiquier();
                test.pieces = new Piece[8][8];
                System.out.println(test.toString());
            }
            case 4 -> {
                clearScreen();
                showMainMenu();
            }

        }
    }

    public static void seeRules() {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            printFile("res/regles/echec.txt");
            System.out.println("Press enter to go back to main menu");
            br.readLine();
            clearScreen();
            showMainMenu();
        } catch (Exception e) {
        }
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.print("\u001b[2J");
    }

    public static void main(String[] args) {
        clearScreen();
        showMainMenu();
    }
}
