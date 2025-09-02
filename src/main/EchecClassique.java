package main;

import java.util.ArrayList;

public class EchecClassique {
    public Echiquier e;
    public ArrayList<Joueur> joueurs;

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
            this.e.addPiece(new Pawn(Piece.WHITE), i, 1);
            this.e.pieces[1][i].deplacementPossible(e, 1, i);
        }
        this.e.addPiece(new Rook(Piece.WHITE), 0, 0);
        this.e.pieces[0][0].deplacementPossible(e, 0, 0);
        this.e.addPiece(new Knight(Piece.WHITE), 1, 0);
        this.e.pieces[0][1].deplacementPossible(e, 1, 0);
        this.e.addPiece(new Bishop(Piece.WHITE), 2, 0);
        this.e.pieces[0][2].deplacementPossible(e, 2, 0);
        this.e.addPiece(new Queen(Piece.WHITE), 3, 0);
        this.e.pieces[0][3].deplacementPossible(e, 3, 0);
        this.e.addPiece(new King(Piece.WHITE), 4, 0);
        this.e.pieces[0][4].deplacementPossible(e, 4, 0);
        this.e.addPiece(new Bishop(Piece.WHITE), 5, 0);
        this.e.pieces[0][5].deplacementPossible(e, 5, 0);
        this.e.addPiece(new Knight(Piece.WHITE), 6, 0);
        this.e.pieces[0][6].deplacementPossible(e, 6, 0);
        this.e.addPiece(new Rook(Piece.WHITE), 7, 0);
        this.e.pieces[0][7].deplacementPossible(e, 7, 0);

        for(int i =0; i <8; i++){
            this.e.addPiece(new Pawn(Piece.BLACK), i, 6);
            this.e.pieces[1][i].deplacementPossible(e, i, 6);
        }
        this.e.addPiece(new Rook(Piece.BLACK), 0, 7);
        this.e.pieces[0][0].deplacementPossible(e, 0, 7);
        this.e.addPiece(new Knight(Piece.BLACK), 1, 7);
        this.e.pieces[0][1].deplacementPossible(e, 1, 7);
        this.e.addPiece(new Bishop(Piece.BLACK), 2, 7);
        this.e.pieces[0][2].deplacementPossible(e, 2, 7);
        this.e.addPiece(new Queen(Piece.BLACK), 3, 7);
        this.e.pieces[0][3].deplacementPossible(e, 3, 7);
        this.e.addPiece(new King(Piece.BLACK), 4, 7);
        this.e.pieces[0][4].deplacementPossible(e, 4, 7);
        this.e.addPiece(new Bishop(Piece.BLACK), 5, 7);
        this.e.pieces[0][5].deplacementPossible(e, 5, 7);
        this.e.addPiece(new Knight(Piece.BLACK), 6, 7);
        this.e.pieces[0][6].deplacementPossible(e, 6, 7);
        this.e.addPiece(new Rook(Piece.BLACK), 7, 7);
        this.e.pieces[0][7].deplacementPossible(e, 7, 7);
    }

    public void jouerParti(){
        int idxJoueur = 0;
        while (true) {
            e.doAMove(joueurs.get(idxJoueur));
            idxJoueur = (idxJoueur + 1)% 2;
            EchecScolaire.clearScreen();
            System.out.println(e.toString());
        }
    }


    public boolean checkChecked(Joueur joueur){ // vérifie si le joueur est mis en échec
        int king_x = -1;
        int king_y = -1;
        for(int x = 0 ; x < 8 ; x++){
            for(int y = 0 ; y < 8 ; y++){
                Piece piece = e.pieces[x][y];                
                if(piece.color == joueur.color && piece.name.equals("king")){
                    king_x = x;
                    king_y = y;    
                }
            }   
        }
        for(int x = 0 ; x < 8 ; x++){
            for(int y = 0 ; y < 8 ; y++){
                Piece piece = e.pieces[x][y];    
                if(piece.color == joueur.color){
                    if(piece.casePossible[king_x][king_y]){
                        return true;
                    }
                }
            }
        }
        return false;
    }

}
