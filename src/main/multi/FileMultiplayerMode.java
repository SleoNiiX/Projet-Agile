package main.multi;

import main.EchecScolaire;
import main.Echiquier;
import main.Joueur;
import main.Pawn;
import main.Piece;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class FileMultiplayerMode {

    private static final Scanner SC = EchecScolaire.sc; // réutilise le scanner global

    public static void start() {
        System.out.println("Multijoueur local via fichier partagé");
        System.out.println("1) Héberger une partie");
        System.out.println("2) Rejoindre une partie");
        int choice = getChoice(1, 2);

        System.out.print("ID de partie (ex: 1234): ");
        String gameId = SC.next().trim();

        if (choice == 1) {
            System.out.print("Ton nom (joueur blanc): ");
            String myName = SC.next().trim();
            runAsHost(gameId, myName);
        } else {
            System.out.print("Ton nom (joueur noir): ");
            String myName = SC.next().trim();
            runAsJoin(gameId, myName);
        }
    }

    private static int getChoice(int min, int max) {
        int input = -1;
        while (input < min || input > max) {
            while (!SC.hasNextInt()) { SC.next(); }
            input = SC.nextInt();
        }
        return input;
    }

    private static void runAsHost(String gameId, String whiteName) {
        FileGameSync sync = new FileGameSync(gameId);
        try {
            sync.hostInit(whiteName);
            System.out.println("Fichier créé: " + sync.getGameFile());
            System.out.println("En attente du joueur noir (join)...");
            waitForJoin(sync);
            runGameLoop(sync, "white", whiteName);
        } catch (IOException e) {
            System.out.println("Erreur hostInit: " + e.getMessage());
        }
    }

    private static void runAsJoin(String gameId, String blackName) {
        FileGameSync sync = new FileGameSync(gameId);
        try {
            File f = sync.getGameFile();
            if (!f.exists()) {
                System.out.println("Partie introuvable: " + f);
                return;
            }
            sync.join(blackName);
            System.out.println("Rejoint la partie: " + f);
            runGameLoop(sync, "black", blackName);
        } catch (IOException e) {
            System.out.println("Erreur join: " + e.getMessage());
        }
    }

    private static void waitForJoin(FileGameSync sync) throws IOException {
        while (true) {
            List<Event> all = sync.readAll();
            boolean hasJoin = false;
            for (Event e : all) {
                if ("join".equals(e.type)) { hasJoin = true; break; }
            }
            if (hasJoin) break;
            sleep(700);
        }
    }

    private static void runGameLoop(FileGameSync sync, String myColor, String myName) {
        while (true) {
            try {
                List<Event> moves = sync.readMoves();

                // Rebuild complet, simple et sûr à chaque tick
                Echiquier board = BoardRebuilder.rebuildFromMoves(moves);

                EchecScolaire.clearScreen();
                System.out.println(board.toString());
                String toPlay = BoardRebuilder.nextToPlay(moves);
                System.out.println("Au trait: " + toPlay + " | Vous êtes: " + myColor);
                System.out.println("Fichier: " + sync.getGameFile().getAbsolutePath());

                if (!toPlay.equals(myColor)) {
                    sleep(800);
                    continue;
                }

                // --- Mon tour ---
                Joueur joueurCourant = new Joueur(myName, "white".equals(myColor) ? Piece.WHITE : Piece.BLACK);

                // 1) Sélection départ (safe, ne touche pas à deplacementPossible)
                int[] from = board.getCoordonnéesDépartValide(
                        joueurCourant,
                        "entrez la case de départ (ex: a2): "
                );

                // 2) Aperçu en couleurs sans deplacementPossible (utilise toString(x,y) patché)
                System.out.println(board.toString(from[0], from[1]));

                // 3) Sélection arrivée (safe)
                int[] to = board.getCoordonnéesArrivéeValide2(
                        joueurCourant,
                        "entrez la case d'arrivée (ex: a4): ",
                        from
                );

                // 4) Validation non-destructive avant écriture
                Piece p = board.pieces[from[1]][from[0]];
                if (p == null) {
                    System.out.println("Aucune pièce sur la case de départ.");
                    sleep(700);
                    continue;
                }
                if (("white".equals(myColor) && p.color != Piece.WHITE) ||
                    ("black".equals(myColor) && p.color != Piece.BLACK)) {
                    System.out.println("Ce n'est pas votre pièce.");
                    sleep(700);
                    continue;
                }
                if (!p.isMovementValid(from[0], from[1], to[0], to[1], board)) {
                    System.out.println("Coup invalide.");
                    sleep(700);
                    continue;
                }

                // 5) Promotion éventuelle (utilise le scanner global)
                String promo = null;
                if (p instanceof Pawn) {
                    boolean reachLast = (p.color == Piece.WHITE && to[1] == 7) || (p.color == Piece.BLACK && to[1] == 0);
                    if (reachLast) {
                        System.out.print("Promotion (Q/R/B/K, défaut Q): ");
                        String in = SC.next().trim().toUpperCase();
                        if (in.matches("[QRBK]")) promo = in; else promo = "Q";
                    }
                }

                // 6) Re-vérifier le tour juste avant append (l'autre a pu jouer)
                int expectedNext = sync.lastSeq() + 1;
                if (!BoardRebuilder.nextToPlay(sync.readMoves()).equals(myColor)) {
                    continue;
                }

                // 7) Append de l'event
                Event mv = Event.move(
                        expectedNext,
                        myColor,
                        toSquare(from[0], from[1]),
                        toSquare(to[0], to[1]),
                        promo,
                        System.currentTimeMillis()
                );
                sync.appendMove(mv);

                sleep(400);

            } catch (IOException ex) {
                System.out.println("Erreur I/O: " + ex.getMessage());
                sleep(1000);
            }
        }
    }

    private static String toSquare(int x, int y) {
        char file = (char) ('a' + x);
        char rank = (char) ('1' + y);
        return "" + file + rank;
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}
