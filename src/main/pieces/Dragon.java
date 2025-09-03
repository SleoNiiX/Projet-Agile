package main.pieces;
import main.*;

public class Dragon extends Piece {
    public Dragon(int color) {

        super("dragon", color, "★", "☆");
    }

    @Override
    public boolean isMovementValid(int startX, int startY, int endX, int endY, Echiquier echiquier) {
        // bornes
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8)
            return false;

        int dx = endX - startX;
        int dy = endY - startY;


        // Empêcher de capturer une pièce alliée
        Piece target = echiquier.pieces[endX][endY];
        if (target != null && target.color == this.color) {
            // System.out.println("Case d'arrivée occupée par une pièce alliée.");
            return false;
        }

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

        if (Math.abs(dx) == Math.abs(dy) || ((Math.abs(dx) == 1 && Math.abs(dy) == 2) || (Math.abs(dx) == 2 && Math.abs(dy) == 1)))
            return true;
        return false;
    }

    

    public Dragon clone() {
        Dragon nouveau = new Dragon(this.color);
        return nouveau;
    }
    
    public void deplacementPossible(Echiquier e, int x, int y) {
        this.casePossible = new boolean[e.pieces.length][e.pieces[1].length];
        for (int i = 0; i < e.pieces.length; i++) {
            for (int j = 0; j < e.pieces[i].length; j++) {
                if (i != x && j != y)
                    this.casePossible[i][j] = this.isMovementValid(x, y, j, i, e);
            }
        }
    }

    

    //🐉
}
