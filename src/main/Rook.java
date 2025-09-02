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

    @Override
    protected String getSymbol() {
        return this.symbol[color];
    }
}
