package main;

public class King extends Piece {

    public King(int color) {
        super("king", color, "♚", "♔");
    }

    @Override
    protected String getSymbol() {
        return this.symbol[color];
    }

    @Override
    public boolean isMovementValid(int startX, int startY, int endX, int endY, Echiquier echiquier) {
        // 1) bornes
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8)
            return false;

        int dx = Math.abs(endX - startX);
        int dy = Math.abs(endY - startY);

        // 2) doit bouger et d'au plus 1 case dans chaque axe
        if (dx == 0 && dy == 0)
            return false; // ne pas rester sur place
        if (dx > 1 || dy > 1)
            return false; // >1 case = interdit (hors roque)

        // 3) case d'arrivée: pas de pièce alliée
        Piece target = echiquier.pieces[endY][endX];
        if (target != null && target.color == this.color)
            return false;

        return true;
    }
    // TODO : ajouter le roque

    @Override
    public void deplacementPossible(Echiquier e, int x, int y) {
        this.casePossible = new boolean[e.pieces.length][e.pieces[1].length];
        for (int i = 0; i < this.casePossible.length; i++) {
            for (int j = 0; j < this.casePossible[1].length; j++) {
                this.casePossible[i][j] = isMovementValid(x, y, j, i, e);
            }
        }
    }

    public boolean estBloque(){
        for(int i = 0; i < this.casePossible.length; i++){
            for(int j = 0; j < this.casePossible[i].length; j++){
                if(this.casePossible[i][j]) return false;
            }
        }
        return true;
    }
}
