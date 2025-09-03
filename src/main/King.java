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

        // 2) mouvement classique du roi (1 case max dans chaque direction)
        if (dx == 0 && dy == 0)
            return false;
        if (dx <= 1 && dy <= 1) {
            Piece target = echiquier.pieces[endY][endX];
            if (target != null && target.color == this.color)
                return false;
            return true;
        }

        // 3) cas particulier : le roque (dx == 2, dy == 0)
        if (dy == 0 && dx == 2) {
            if (this.hasMoved)
                return false;

            int direction = (endX > startX) ? 1 : -1;
            int rookX = (direction == 1) ? 7 : 0; // tour sur a ou h
            Piece rook = echiquier.pieces[startY][rookX];

            // Vérifier la tour
            if (rook == null || !(rook instanceof Rook) || rook.color != this.color || rook.hasMoved)
                return false;

            // Vérifier que toutes les cases entre roi et tour sont vides
            for (int x = startX + direction; x != rookX; x += direction) {
                if (echiquier.pieces[startY][x] != null)
                    return false;
            }

            // (Optionnel : vérifier que le roi n’est pas en échec ou ne traverse pas une
            // case contrôlée)
            return true;
        }

        return false;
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
