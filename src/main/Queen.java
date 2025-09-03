package main;

public class Queen extends Piece {

    public Queen(int color) {
        super("Queen", color, "♛", "♕");

    }

    @Override
    public boolean isMovementValid(int startX, int startY, int endX, int endY, Echiquier echiquier) {

        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
            return false;
        }

        int dx = endX - startX;
        int dy = endY - startY;

        int mul_x = dx > 0 ? 1 : -1;
        int mul_y = dy > 0 ? 1 : -1;

        int check_x = 1;
        int check_y = 1;

        if (dx == 0 && dy == 0)
            return false;

        while (check_x < Math.abs(dx) && check_y < Math.abs(dy)) {
            if (echiquier.pieces[check_y * mul_y + startY][check_x * mul_x + startX] == null) {
                check_x++;
                check_y++;
            } else {
                return false;
            }
        }

        if (Math.abs(dx) == Math.abs(dy))
            return true;

        if (dx == 0 ^ dy == 0) {
            return true;
        }

        return true;
    }

    public void deplacementPossible(Echiquier e, int x, int y) {
        this.casePossible = new boolean[e.pieces.length][e.pieces[1].length];
        for (int i = 0; i < e.pieces.length; i++) {
            for (int j = 0; j < e.pieces[i].length; j++) {
                this.casePossible[i][j] = this.isMovementValid(x, y, j, i, e);
            }
        }
    }

    public boolean estBloque() {
        for (int i = 0; i < this.casePossible.length; i++) {
            for (int j = 0; j < this.casePossible[i].length; j++) {
                if (this.casePossible[i][j])
                    return false;
            }
        }
        return true;
    }
}
