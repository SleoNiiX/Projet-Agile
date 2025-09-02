package main;

import java.util.ArrayList;

public class EchecClassique {
    Echiquier e;
    ArrayList<Joueur> joueurs;

    public EchecClassique(){
        this.e = new Echiquier();
        this.joueurs = new ArrayList<>();
        this.defJoueur();
        this.placementDesPieces();
    }

    private void defJoueur(){
        for(int i = 0; i <= 1; i++){
            System.out.println("Entré le nom du joueur " + (i+1) + ": ");
            this.joueurs.add(new Joueur(EchecScolaire.sc.next(), i));
        }
    }

    private void placementDesPieces(){
        for(int i =0; i <8; i++){
            this.e.addPiece(new Pawn(Piece.BLACK), i, 1);
        }
        this.e.addPiece(new Rook(Piece.BLACK), 0, 0);
        this.e.addPiece(new Knight(Piece.BLACK), 1, 0);
        this.e.addPiece(new Bishop(Piece.BLACK), 2, 0);
        this.e.addPiece(new Queen(Piece.BLACK), 3, 0);
        this.e.addPiece(new King(Piece.BLACK), 4, 0);
        this.e.addPiece(new Bishop(Piece.BLACK), 5, 0);
        this.e.addPiece(new Knight(Piece.BLACK), 6, 0);
        this.e.addPiece(new Rook(Piece.BLACK), 7, 0);

        for(int i =0; i <8; i++){
            this.e.addPiece(new Pawn(Piece.WHITE), i, 6);
        }
        this.e.addPiece(new Rook(Piece.WHITE), 0, 7);
        this.e.addPiece(new Knight(Piece.WHITE), 1, 7);
        this.e.addPiece(new Bishop(Piece.WHITE), 2, 7);
        this.e.addPiece(new Queen(Piece.WHITE), 3, 7);
        this.e.addPiece(new King(Piece.WHITE), 4, 7);
        this.e.addPiece(new Bishop(Piece.WHITE), 5, 7);
        this.e.addPiece(new Knight(Piece.WHITE), 6, 7);
        this.e.addPiece(new Rook(Piece.WHITE), 7, 7);
    }

    public void jouerParti(){
        int idxJoueur = 0;
        while (true) {
            String  joueurActuel = idxJoueur == 0 ? "white" : "black";
            Echiquier.doAMove(e, joueurActuel);
            EchecScolaire.clearScreen();
            System.out.println(e.toString());
        }
    }
}
