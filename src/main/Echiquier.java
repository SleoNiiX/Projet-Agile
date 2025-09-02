package main;

import java.util.Scanner;

public class Echiquier {
    
    public Piece[][] pieces;
    public Scanner sc;
    
    public Echiquier() {
        this.pieces = new Piece[8][8];
        this.sc = new Scanner(System.in);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        // sb.append("  +------------------------+\n");
        sb.append("    a b c d e f g h\n");
        for (int row = 7; row >= 0; row--) {
            sb.append(row + 1).append(" | ");
            for (int col = 0; col < 8; col++) {
                Piece piece = pieces[row][col];
                if (piece != null) {
                    sb.append(""+piece.getSymbol()).append(" ");
                } else {
                    sb.append(". ");
                }
            }
            
            sb.append("| ").append(row + 1).append("\n");
        }
        sb.append("    a b c d e f g h\n");
        // sb.append("  +------------------------+\n");
        return sb.toString();
    }


    public static void main(String[] args) {
         Echiquier ech = new Echiquier();
        ech.pieces = new Piece[8][8];
        ech.pieces[1][0] = new Pawn(Pawn.WHITE); // a2 (blanc)
        ech.pieces[6][0] = new Pawn(Pawn.BLACK); // a7 (noir)
        ech.pieces[3][4] = new Pawn(Pawn.WHITE); // e4 (blanc), juste pour des tests


        System.out.println(ech.toString());

        System.out.println(ech.getPiece('e', 4).color);
        testerQuelquesMovements(ech);

        moveAPiece(ech, 'a', 2, 'a', 4);
        System.out.println(ech.toString());
    }

    public Piece getPiece(char x, int y){
        int int_x = ((int)x - ((int)'a'));
        y--;
        return pieces[y][int_x];
    }

    public Piece askAPiece(Scanner sc, int taille_x, int taille_y){
        char x = 'Z';
        while (x - 'a' + 1 > taille_x || x - 'a' + 1 < 1) {
            x = sc.next().charAt(0);
        }
        int y = -1;
        while (y < 1 || y > taille_y) {
            y = sc.nextInt();
        }
        return getPiece(x, y);
    }


    public static void testerQuelquesMovements(Echiquier ech) {
        System.out.println("Blanc a2 -> a4 (2 cases) : " + ech.pieces[1][0].isMovementValid(0,1,0,3,ech)); // true
        System.out.println("Blanc a2 -> a3 (1 case) : " + ech.pieces[1][0].isMovementValid(0,1,0,2,ech)); // true
        System.out.println("Noir  a7 -> a5 (2 cases) : " + ech.pieces[6][0].isMovementValid(0,6,0,4,ech)); // true
        System.out.println("Noir  a7 -> a6 (1 case) : " + ech.pieces[6][0].isMovementValid(0,6,0,5,ech)); // true
    }

    public static boolean moveAPiece(Echiquier ech, char from_x, int from_y, char to_x, int to_y){
        Piece piece = ech.getPiece(from_x, from_y);
        if(piece.isMovementValid(from_x - 'a', from_y-1, to_x - 'a', to_y-1, ech)){
            ech.pieces[from_y-1][from_x - 'a'] = null;
            ech.pieces[to_y-1][to_x - 'a'] = piece;
        }
        else{
            System.out.println("Mouvement impossible");
            return false;
        }
        return true;
    }
}

