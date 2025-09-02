package main;

public class Queen extends Piece{

    public Queen(int color){
        super("Queen", color, "♛", "♕");

    }

    @Override 
    public boolean isMovementValid(int startX, int startY, int endX, int endY, Echiquier echiquier) {

        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
            return false;
        }

        int dx = endX - startX;
        int dy = endY - startY;

        if(Math.abs(dx) == Math.abs(dy)) return true;

        if(dx == 0 ^ dy == 0){
            return true;
        }

        return false;
    }
    
    public void deplacementPossible(Echiquier e, int x, int y){
        this.casePossible = new boolean[e.pieces.length][e.pieces[1].length];
        for(int i = 0; i < e.pieces.length; i++){
            for(int j = 0; j < e.pieces[i].length; j++){
                this.casePossible[i][j] = this.isMovementValid(x, y, j, i, e);
            }
        }
    }
}
