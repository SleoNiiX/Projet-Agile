package main;

public class King extends Piece {

    public King(int color) {
        super("king", color, "♚", "♔");
    }

    @Override
    public boolean isMovementValid(int startX, int startY, int endX, int endY, Echiquier echiquier) {
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
            return false;
        }

        int dx = endX - startX;
        int dy = endY - startY;

        return !(dx > 1 || dy > 1);
    }

}
