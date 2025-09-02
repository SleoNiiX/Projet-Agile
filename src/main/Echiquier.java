package main;

import java.util.Scanner;

public class Echiquier {

    public static final int SIZE = 8;
    public Piece[][] pieces;
    public final Scanner sc;

    public Echiquier() {
        this.pieces = new Piece[SIZE][SIZE];
        this.sc = new Scanner(System.in);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("    a b c d e f g h\n");
        for (int row = 7; row >= 0; row--) {
            sb.append(row + 1).append(" | ");
            for (int col = 0; col < 8; col++) {
                Piece piece = pieces[row][col];
                if (piece != null) sb.append(piece.getSymbol()).append(" ");
                else sb.append(". ");
            }
            sb.append("| ").append(row + 1).append("\n");
        }
        sb.append("    a b c d e f g h\n");
        return sb.toString();
    }

    public String toString(String emplacement){
        int[] a = parseSquare(emplacement);
        int fromX = a[0], fromY = a[1];
        if (!inBounds(fromX, fromY)) return null;
        Piece p = this.pieces[fromY][fromX];
        StringBuilder sb = new StringBuilder();
        sb.append("    a b c d e f g h\n");
        for (int row = 7; row >= 0; row--) {
            sb.append(row + 1).append(" | ");
            for (int col = 0; col < 8; col++) {
                Piece piece = pieces[row][col];
                if (piece != null) sb.append(piece.getSymbol()).append(" ");
                else if(p.casePossible[row][col]) sb.append("\033[32m. \033[0m");
                else sb.append(". ");
            }
            sb.append("| ").append(row + 1).append("\n");
        }
        sb.append("    a b c d e f g h\n");
        return sb.toString();
    }

    public static boolean inBounds(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }

    public static int[] parseSquare(String s) {
        if (s == null) return null;
        s = s.trim().toLowerCase();
        if (!s.matches("^[a-h][1-8]$")) return null;
        int x = s.charAt(0) - 'a';
        int y = s.charAt(1) - '1';
        return new int[]{x, y};
    }

    public String askSquare(String prompt) {
        while (true) {
            System.out.print(prompt);
            String token = sc.next();
            int[] xy = parseSquare(token);
            if (xy != null) return token.trim().toLowerCase();
            System.out.println("Coordonnées invalides. Format attendu : a1..h8.");
        }
    }

    //acces aux pieces

    public void addPiece(Piece piece, int x, int y) {
        if (inBounds(x, y)) pieces[y][x] = piece;
    }

    public Piece getPiece(char file, int rank) {
        int x = Character.toLowerCase(file) - 'a';
        int y = rank - 1;
        if (!inBounds(x, y)) return null;
        return pieces[y][x];
    }

    public Piece getPiece(String square) {
        int[] xy = parseSquare(square);
        if (xy == null) return null;
        return pieces[xy[1]][xy[0]];
    }

    public void promotePawn(Pawn pawn, int x, int y) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Promotion ! Choisissez une pièce (Q = Dame, R = Tour, B = Fou, K = Cavalier) : ");
        String choix = sc.nextLine().trim().toUpperCase();
        Piece newPiece;

        switch (choix) {
            case "R":
                newPiece = new Rook(pawn.getColor());
                break;
            case "B":
                newPiece = new Bishop(pawn.getColor());
                break;
            case "K":
                newPiece = new Knight(pawn.getColor());
                break;
            case "Q":
            default:
                newPiece = new Queen(pawn.getColor());
                break;
        }
        pieces[y][x] = newPiece;
    }

    //deplacements

    // Nouvelle API : from/to sous forme "a2", "a4".
    public static boolean moveAPiece(Echiquier ech, String from, String to) {
        int[] a = parseSquare(from);
        int[] b = parseSquare(to);
        if (a == null || b == null) {
            System.out.println("Coordonnées invalides. Ex: a2 a4");
            return false;
        }
        int fromX = a[0], fromY = a[1], toX = b[0], toY = b[1];

        if (!inBounds(fromX, fromY) || !inBounds(toX, toY)) {
            System.out.println("Case hors échiquier.");
            return false;
        }

        Piece piece = ech.pieces[fromY][fromX];
        if (piece == null) {
            System.out.println("Aucune pièce en " + from.toLowerCase());
            return false;
        }

        // Empêcher de capturer une pièce alliée
        Piece target = ech.pieces[toY][toX];
        if (target != null && target.color == piece.color) {
            System.out.println("Case d'arrivée occupée par une pièce alliée.");
            return false;
        }

        if (!piece.isMovementValid(fromX, fromY, toX, toY, ech)) {
            System.out.println("Mouvement invalide pour " + piece.name + " de " + from + " vers " + to);
            return false;
        }

        ech.pieces[fromY][fromX] = null;
        ech.pieces[toY][toX] = piece;
        
        //Systeme pour promotion
        if (piece instanceof Pawn pawn && pawn.canPromote(toY)) {
            ech.promotePawn(pawn, toX, toY);
        }  
        return true;
    }

    //nouvelle logique
    public static boolean moveAPiece(Echiquier ech, char from_x, int from_y, char to_x, int to_y) {
        return moveAPiece(ech, ("" + from_x + from_y), ("" + to_x + to_y));
    }


    public boolean doAMove(Joueur joueur) {
        String color = joueur.getColor();
        if (!"black".equals(color) && !"white".equals(color)) return false;

        String from, to;
        do {
            from = askSquare(joueur.getName() + ", entrez la case de départ (ex: a2): ");
            System.out.println(this.toString(from));
            to   = askSquare(joueur.getName() + ", entrez la case d'arrivée (ex: a4): ");
        } while (!moveAPiece(this, from, to));
        return true;
    }

    //démo

    public static void testerQuelquesMovements(Echiquier ech) {
        System.out.println("Blanc a2 -> a4 (2 cases) : " + ech.pieces[1][0].isMovementValid(0, 1, 0, 3, ech));
        System.out.println("Blanc a2 -> a3 (1 case) : " + ech.pieces[1][0].isMovementValid(0, 1, 0, 2, ech));
        System.out.println("Noir  a7 -> a5 (2 cases) : " + ech.pieces[6][0].isMovementValid(0, 6, 0, 4, ech));
        System.out.println("Noir  a7 -> a6 (1 case) : " + ech.pieces[6][0].isMovementValid(0, 6, 0, 5, ech));
    }

    public static void main(String[] args) {
        Echiquier ech = new Echiquier();
        ech.pieces[1][0] = new Pawn(Pawn.WHITE);   // a2
        //ech.pieces[2][0] = new Pawn(Pawn.WHITE);   // a2
        ech.pieces[6][0] = new Pawn(Pawn.BLACK);   // a7
        ech.pieces[3][4] = new Pawn(Pawn.WHITE);   // e4
        ech.pieces[0][7] = new Rook(Rook.BLACK);   // h1
        ech.pieces[2][7] = new Bishop(Bishop.BLACK); // h3
        ech.pieces[2][4] = new King(King.WHITE);   // e3
        ech.pieces[2][3] = new Knight(Knight.WHITE); // d3

        System.out.println(ech);

        System.out.println(ech.getPiece('e', 4).color);
        testerQuelquesMovements(ech);

        moveAPiece(ech, "a2", "a4");
        System.out.println(ech);

        Joueur j1 = new Joueur("Alice", 0);
        while (true) {
            ech.doAMove(j1);
            System.out.println(ech);
        }
    }
}
