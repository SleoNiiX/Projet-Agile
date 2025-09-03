package main;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import sun.misc.Signal;

import main.mode.Positioner;
import main.mode.PositionerClassic;
import main.mode.PositionerChess960;
public class EchecScolaire {
    public static Scanner sc = new Scanner(System.in);

    public static void showMainMenu(){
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
                break;
            case 2:
                seeRules();
                break;
            case 3:
                break;
        }
    }

    
    public static int getChoice(int min, int max) {
        int input = -1;

        while (true) {
            System.out.print("Ton choix (" + min + "-" + max + "): ");

            if (!sc.hasNextLine()) {
                System.out.println("\nRien lu (peut-être Ctrl+D), recommence !");
                sc = new Scanner(System.in);
                continue;
            }

            if (sc.hasNextInt()) {
                input = sc.nextInt();
                sc.nextLine();

                if (input >= min && input <= max) {
                    return input;
                } else {
                    System.out.println("Choix invalide, recommence !");
                }
            } else {
                System.out.println("Merci d’entrer un nombre !");
                sc.nextLine();
            }
        }
    }


   

    public static void printFile(String path){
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

public static void selectMode(){
    System.out.println("\nSélectionne le mode de jeu :");
    System.out.println("1. Solo vs IA");
    System.out.println("2. Multijoueur");
    System.out.println("3. J1 vs J2");
    System.out.println("4. Fischer Random (Chess960)");
    System.out.println("5. Dragon");
    System.out.println("6. Retour");

    int mode = getChoice(1,5);

    switch(mode){
        case 1 ->{
            System.out.println("Mode choisi : Vs IA");
            Echiquier test = new Echiquier();
            test.pieces = new Piece[8][8];
            System.out.println(test.toString());
        }
        case 2 -> {
            System.out.println("Mode choisi : Multijoueur (fichier partagé)");
            main.multi.FileMultiplayerMode.start();
        }
        case 3 ->{
            System.out.println("Mode choisi : J1 vs J2 (classique)");
            EchecClassique game = new EchecClassique(Positioner.classic());
            System.out.println(game.e.toString());
            game.jouerParti();
        }
        case 4 ->{
            System.out.println("Mode choisi : Fischer Random (Chess960)");
            EchecClassique game = new EchecClassique(Positioner.chess960());
            System.out.println(game.e.toString());
            game.jouerParti();
        }
        case 5 ->{
            System.out.println("Mode choisi : Dragon");
            EchecClassique game = new EchecClassique(Positioner.dragon());
            System.out.println(game.e.toString());
            game.jouerParti();
        }
        case 6 ->{
            clearScreen();
            showMainMenu();
        }
    }
}

    public static void seeRules(){
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            printFile("res/regles/echec.txt");
            System.out.println("Press enter to go back to main menu");
            br.readLine();
            clearScreen();
            showMainMenu();
        } catch (Exception e) {}
    }

    public static void clearScreen() {
      System.out.print("\u001b[2J");
    }

    public static void main(String[] args) {
    // Intercepter Ctrl+C
        Signal.handle(new Signal("INT"), sig -> {
            // rien d’autre → la boucle de getChoice() continue
        });

        // Intercepter Ctrl+Z (Linux/Mac, SIGTSTP)
        try {
            Signal.handle(new Signal("TSTP"), sig -> {
            });
        } catch (IllegalArgumentException e) {
            // Windows n’a pas SIGTSTP
        }

        showMainMenu();
    }
}
