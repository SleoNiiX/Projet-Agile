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
            System.out.println("Tentative de roque pour " + (this.color == Piece.WHITE ? "blanc" : "noir"));

            if (this.hasMoved) {
                System.out.println("Échec : le roi a déjà bougé.");
                return false;
            }

            int direction = (endX > startX) ? 1 : -1;
            int rookX = (direction == 1) ? 7 : 0; // tour sur a ou h
            Piece rook = echiquier.pieces[startY][rookX];

            if (rook == null) {
                System.out.println("Échec : pas de tour trouvée.");
                return false;
            }
            if (!(rook instanceof Rook)) {
                System.out.println("Échec : la pièce en " + rookX + " n'est pas une tour.");
                return false;
            }
            if (rook.color != this.color) {
                System.out.println("Échec : tour de couleur différente.");
                return false;
            }
            if (rook.hasMoved) {
                System.out.println("Échec : la tour a déjà bougé.");
                return false;
            }

            for (int x = startX + direction; x != rookX; x += direction) {
                if (echiquier.pieces[startY][x] != null) {
                    System.out.println("Échec : chemin bloqué en " + x);
                    return false;
                }
            }

            System.out.println("Roque autorisé !");
            return true;
        }

        return false;
    }
    // TODO : ajouter le roque


    public King clone() {
        King nouveau = new King(this.color);
        return nouveau;
    }


    @Override
    public void deplacementPossible(Echiquier e, int x, int y) {
        this.casePossible = new boolean[e.pieces.length][e.pieces[1].length];
        for (int i = 0; i < this.casePossible.length; i++) {
            for (int j = 0; j < this.casePossible[1].length; j++) {
                this.casePossible[i][j] = isMovementValid(x, y, j, i, e);
            }
        }
    }

}
