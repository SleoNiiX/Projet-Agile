package main;

import java.util.Scanner;

public class Echiquier {
    
    public Piece[][] pieces;
    
    public Echiquier() {
        this.pieces = new Piece[8][8];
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
        Scanner sc = new Scanner(System.in);
        Echiquier ech = new Echiquier();
        ech.pieces = new Piece[8][8];
        ech.pieces[0][0] = new Pawn("white");
        ech.pieces[1][0] = new Pawn("black");
        ech.pieces[3][4] = new Pawn("white");

        System.out.println(ech.toString());

        System.out.println(ech.getPiece('e', 4).color);

        System.out.println(ech.askAPiece(sc, ech.pieces.length, ech.pieces[0].length).color);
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
}
