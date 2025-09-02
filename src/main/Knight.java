package main;

public class Knight extends Piece{
    public Knight(int color) {
        super("knight", color,"♞", "♘");
    }

    @Override
    public boolean isMovementValid(int startX, int startY, int endX, int endY, Echiquier echiquier) {
        // bornes
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
            return false;
        }

        int dx = endX - startX;
        int dy = endY - startY;
        dx = Math.abs(dx);
        dy = Math.abs(dy);

        return (dx == 1 && dy == 2) ^ (dx == 2 && dy == 1);
        

    }

}
