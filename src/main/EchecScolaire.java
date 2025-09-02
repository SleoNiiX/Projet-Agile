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
                selectMode();
            case 2:
                seeRules();
            case 3:
                break;
        }
    }

    public static int getChoice(int min, int max) {
        int input = -1;
        while (input > max || input < min) {
            input = sc.nextInt();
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

        switch (mode) {
            case 1 -> {
                System.out.println("Mode choisi : Vs IA");
                Echiquier test = new Echiquier();
                test.pieces = new Piece[8][8];
                test.toString();
                System.out.println(test.toString());
            }
            case 2 -> {
                System.out.println("Mode choisi : Multijoueur");
                Echiquier test = new Echiquier();
                test.pieces = new Piece[8][8];
                test.toString();
                System.out.println(test.toString());
            }
            case 3 -> {
                System.out.println("Mode choisi : J1 vs J2");
                Echiquier test = new Echiquier();
                test.pieces = new Piece[8][8];
                test.toString();
                System.out.println(test.toString());
            }
            case 4 -> showMainMenu();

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
        System.out.print("\u001b[2J");
    }

    public static void main(String[] args) {
        showMainMenu();
    }
}
