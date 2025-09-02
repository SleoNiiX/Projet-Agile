package main;

public class Rook extends Piece {

    public Rook(int color) {
        super("rook", color, "♜", "♖");
    }

    @Override
    public boolean isMovementValid(int startX, int startY, int endX, int endY, Echiquier echiquier) {
        // bornes
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
            return false;
        }

        int dx = endX - startX;
        int dy = endY - startY;

        return dx == 0 ^ dy == 0;
    }

    protected String getSymbol() {
        return this.symbol[color];
    }

    public void deplacementPossible(Echiquier e, int x, int y){
        this.casePossible = new boolean[e.pieces.length][e.pieces[1].length];
        for(int i = 0; i < e.pieces.length; i++){
            for(int j = 0; j < e.pieces[i].length; j++){
                if(i != x && j != y) this.casePossible[i][j] = this.isMovementValid(x, y, j, i, e);
            }
        }
    }
}
