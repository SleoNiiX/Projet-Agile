package main;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        showMainMenu();
    }

    public static void showMainMenu(){
        Scanner sc = new Scanner(System.in);
        printFile("res/ascii/logo.txt");
        System.out.println("\n\n");
        System.out.println("1. Jouer");
        System.out.println("2. Règles");
        System.out.println("3. Quitter");
        int input = getChoice(sc, 1,3);
        switch (input) {
            case 1:
                selectMode();
                break;
            case 2:
                seeRules();
                break;
            case 3:
                showMainMenu();
                break;
        }
    }

    public static int getChoice(Scanner sc, int min, int max){
        int input = -1;
        while (input > max || input < min) {
            input = sc.nextInt();
        }
        return input;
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

public static void selectMode(){}

public static void seeRules(){
    printFile("res/regles/echec.txt");
    showMainMenu();
}



}
