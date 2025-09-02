package main;

public class Bishop extends Piece{
    public Bishop(int color) {

        super("Bishop",color, "♟", "♙");
    }

    protected String getSymbol() {
        return this.symbol[color];
    }

  @Override
    public boolean isMovementValid(int startX, int startY, int endX, int endY, Echiquier echiquier) {
        // bornes
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) return false;

        int dx = endX - startX;
        int dy = endY - startY;

        if(Math.abs(dx) == Math.abs(dy)) return true;
        return false;
    }
}