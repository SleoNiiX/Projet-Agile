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
                if (piece != null) {
                    sb.append(piece.getSymbol()).append(" ");
                } else {
                    sb.append(". ");
                }
            }
            sb.append("| ").append(row + 1).append("\n");
        }
        sb.append("    a b c d e f g h\n");
        return sb.toString();
    }

    public String toString(int x, int y) {
        Piece p = this.pieces[y][x];
        boolean[][] possible = (p != null) ? p.casePossible : null;

        StringBuilder sb = new StringBuilder();
        sb.append("    a b c d e f g h\n");
        for (int row = 7; row >= 0; row--) {
            sb.append(row + 1).append(" | ");
            for (int col = 0; col < 8; col++) {
                Piece at = pieces[row][col];

                if (possible != null && possible[row][col]) {
                    // Case atteignable par la pièce sélectionnée
                    if (at == null) {
                        // Libre -> vert
                        sb.append("\033[32m").append("x ").append("\033[0m");
                    } else if (at.color != p.color) {
                        // Capture -> rouge (on affiche le symbole de l'adversaire en rouge)
                        sb.append("\033[31m").append(at.getSymbol()).append(" ").append("\033[0m");
                    } else {
                        // (Normalement pas atteignable car même couleur, au cas où)
                        sb.append(at.getSymbol()).append(" ");
                    }
                } else {
                    // Affichage normal
                    if (at != null) {
                        sb.append(at.getSymbol()).append(" ");
                    } else {
                        sb.append(". ");
                    }
                }
            }
            sb.append("| ").append(row + 1).append("\n");
        }
        sb.append("    a b c d e f g h\n");
        return sb.toString();
    }

    public Echiquier copy(){
        Echiquier nouveau = new Echiquier();

        nouveau.pieces = new Piece[this.pieces.length][this.pieces[0].length];
            for(int y = 0 ; y < this.pieces[0].length ; y++){
                nouveau.pieces[y] = this.pieces[y].clone();
            }
        return nouveau;
    }

    // public String toString(int x, int y){
    // Piece p = this.pieces[y][x];
    // StringBuilder sb = new StringBuilder();
    // sb.append(" a b c d e f g h\n");
    // for (int row = 7; row >= 0; row--) {
    // sb.append(row + 1).append(" | ");
    // for (int col = 0; col < 8; col++) {
    // Piece piece = pieces[row][col];
    // if (piece != null) sb.append(piece.getSymbol()).append(" ");
    // else if(p.casePossible[row][col]) {
    // sb.append("\033[32m" + "x " + "\033[0m");
    // }
    // else sb.append("x ");
    // }
    // sb.append("| ").append(row + 1).append("\n");
    // }
    // sb.append(" a b c d e f g h\n");
    // return sb.toString();
    // }

    public static boolean inBounds(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }

    public static int[] parseSquare(String s) {
        if (s == null)
            return null;
        s = s.trim().toLowerCase();
        if (!s.matches("^[a-h][1-8]$"))
            return null;
        int x = s.charAt(0) - 'a';
        int y = s.charAt(1) - '1';
        return new int[] { x, y };
    }

    public String askSquare(String prompt) {
        while (true) {
            System.out.print(prompt);
            String token = sc.next();
            int[] xy = parseSquare(token);
            if (xy != null)
                return token.trim().toLowerCase();
            System.out.println("Coordonnées invalides. Format attendu : a1..h8.");
        }
    }

    // acces aux pieces

    public void addPiece(Piece piece, int x, int y) {
        if (inBounds(x, y))
            pieces[y][x] = piece;
    }

    public Piece getPiece(char file, int rank) {
        int x = Character.toLowerCase(file) - 'a';
        int y = rank - 1;
        if (!inBounds(x, y))
            return null;
        return pieces[y][x];
    }

    public Piece getPiece(String square) {
        int[] xy = parseSquare(square);
        if (xy == null)
            return null;
        return pieces[xy[1]][xy[0]];
    }

    public void promotePawn(Pawn pawn, int x, int y) {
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

    // deplacements

    // Nouvelle API : from/to sous forme "a2", "a4".
    public static boolean moveAPiece(Echiquier ech, int[] from, int[] to) {
        System.out.println("Le mouvement est effectué");
        int fromX = from[0], fromY = from[1], toX = to[0], toY = to[1];

        Piece piece = ech.pieces[fromY][fromX];
        ech.pieces[fromY][fromX] = null;
        ech.pieces[toY][toX] = piece;

        if (piece instanceof Pawn pawn && pawn.canPromote(toY)) {
            ech.promotePawn(pawn, toX, toY);
        }
        return true;
    }

    // nouvelle logique
    // public static boolean moveAPiece(Echiquier ech, char from_x, int from_y, char
    // to_x, int to_y) {
    // return moveAPiece(ech, ("" + from_x + from_y), ("" + to_x + to_y));

    //nouvelle logique
    // public static boolean moveAPiece(Echiquier ech, char from_x, int from_y, char to_x, int to_y) {
    //     return moveAPiece(ech, ("" + from_x + from_y), ("" + to_x + to_y));
    // }

    public int[] getCoordonnéesDépartValide(Joueur j, String msg) {
        String coordonée;
        int[] a;
        int x, y;
        coordonée = askSquare(j.getName() + " ," + msg);
        a = parseSquare(coordonée);
        x = a[0];
        y = a[1];
        while (!inBounds(x, y) || this.pieces[y][x] == null || this.pieces[y][x].color != j.color
                || this.pieces[y][x].estBloque(this, x, y)) {
            coordonée = askSquare(j.getName() + " ,la case choisie est invalide, " + msg);
            a = parseSquare(coordonée);
            x = a[0];
            y = a[1];
        }
        this.pieces[y][x].deplacementPossible(this, x, y);
        return a;
    }

    public int[] getCoordonnéesArrivéValide(Joueur j, int x, int y, String msg) {
        String coordonée;
        int[] a;
        int xB, yB;
        Piece p = this.pieces[y][x];
        coordonée = askSquare(j.getName() + " ," + msg);
        a = parseSquare(coordonée);
        xB = a[0];
        yB = a[1];
        while (!inBounds(xB, yB) || (this.pieces[yB][xB] != null && this.pieces[yB][xB].color == p.color)
                || !p.casePossible[yB][xB]) {
            coordonée = askSquare(j.getName() + " ,la case choisie est invalide, " + msg);
            a = parseSquare(coordonée);
            xB = a[0];
            yB = a[1];
        }
        return a;
    }

    public int[] getCoordonnéesArrivéeValide2(Joueur j, String msg, int[] from){
    while (true) {
        String token = askSquare(j.getName() + " ,"+ msg);
        int[] xy = parseSquare(token);
        if (xy == null || !inBounds(xy[0], xy[1])) {
            System.out.println("Coordonnées invalides.");
            continue;
        }
        // on interdit juste d'atterrir sur un allié (le reste sera validé par isMovementValid/moveAPiece)
        Piece src = this.pieces[from[1]][from[0]];
        Piece dst = this.pieces[xy[1]][xy[0]];
        if (dst != null && src != null && dst.color == src.color) {
            System.out.println("Case ciblée occupée par un allié.");
            continue;
        }
        return xy;
    }
}

    public boolean doAMove(Joueur joueur) {
        int[] from;
        int[] to;
        do {
            
            from = this.getCoordonnéesDépartValide(joueur, "entrez la case de départ (ex: a2): ");
            Piece p = this.pieces[from[1]][from[0]];
            
            // IMPORTANT : on calcule ses déplacements possibles maintenant
            p.deplacementPossible(this, from[0], from[1]);
            
            // Affichage du plateau en mettant en couleur les cases possibles (vert = libre, rouge = capture)
            System.out.println(this.toString(from[0], from[1]));
            
            to = this.getCoordonnéesArrivéValide(joueur, from[0], from[1], "entrez la case d'arrivée (ex: a4): ");
            
            
            // quand le mouvement laisse le joueur sans echec, alors on effectue l'action pour de vrai
        } while (stillChecked(this, from, to, joueur));
        return moveAPiece(this, from, to);
        }



    public boolean stillChecked(Echiquier ech, int[] from, int[] to, Joueur joueur){ // renvoie true si le joueur est toujours en echec à l'issue du déplacement
        Echiquier ech2 = ech.copy();
        System.out.println("Voici l'échiquier de test");
        System.out.println(ech2.toString());
        moveAPiece(ech2, from, to);
        if(ech2.checkChecked(ech2, joueur.color)){System.out.println("attention tu restes en échec");}
        return ech2.checkChecked(ech2, joueur.color);
    }

    // démo

    public static void testerQuelquesMovements(Echiquier ech) {
        System.out.println("Blanc a2 -> a4 (2 cases) : " + ech.pieces[1][0].isMovementValid(0, 1, 0, 3, ech));
        System.out.println("Blanc a2 -> a3 (1 case) : " + ech.pieces[1][0].isMovementValid(0, 1, 0, 2, ech));
        System.out.println("Noir  a7 -> a5 (2 cases) : " + ech.pieces[6][0].isMovementValid(0, 6, 0, 4, ech));
        System.out.println("Noir  a7 -> a6 (1 case) : " + ech.pieces[6][0].isMovementValid(0, 6, 0, 5, ech));
    }

    public static void main(String[] args) {
        Echiquier ech = new Echiquier();
        ech.pieces[1][0] = new Pawn(Pawn.WHITE);
        ech.pieces[0][1] = new Pawn(Pawn.WHITE);
        ech.pieces[0][0] = new King(King.WHITE);
        ech.pieces[0][7] = new Rook(Rook.WHITE); // h1
        ech.pieces[4][1] = new King(King.BLACK);
        ech.pieces[0][7] = new Rook(Rook.WHITE);   // h1
        ech.pieces[7][5] = new Bishop(Bishop.BLACK); // h3
        ech.pieces[5][3] = new Knight(Knight.WHITE); // d3

        System.out.println(ech);

        System.out.println(ech);

        Joueur j1 = new Joueur("Alice", 1);
        while (true) {
            if (ech.checkChecked(ech, 1)) {
                System.out.println("ATTENTION vous êtes en echec");
            }
            ech.doAMove(j1);
            System.out.println(ech);
        }
    }

    public boolean checkChecked(Echiquier ech, int joueur_color) { // vérifie si le joueur est mis en échec
        int king_x = -1;
        int king_y = -1;
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = ech.pieces[x][y];
                if (piece != null) {
                    if (piece.color == joueur_color && piece.name.equals("king")) {
                        king_x = x;
                        king_y = y;
                        System.out.println("Roi trouvé en " + x + "" + y);
                    }
                }
            }
        }
        for (int x2 = 0; x2 < 8; x2++) {
            for (int y2 = 0; y2 < 8; y2++) {
                Piece piece = ech.pieces[y2][x2];
                if (piece != null) { // ne pas analyser si la case est vide
                    if (piece.color != joueur_color) { // vérification de la couleur de la piece (elle doit être une
                                                       // pièce adverse)
                        piece.deplacementPossible(ech, x2, y2);// regénération des cases possiblesp pour "piece"
                        if (piece.casePossible[king_x][king_y]) { // vérification de l'état de la case du roi
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
