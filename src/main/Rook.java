package main;

import java.util.ArrayList;

public class Rook extends Piece {

    public Rook(int color) {
        super("rook", color, "♜", "♖");
    }

    public ArrayList<Piece> getPathPieces(int startX, int startY, int endX, int endY, Echiquier echiquier) {
        ArrayList<Piece> fromPath = new ArrayList<Piece>();

        int dx = endX - startX;
        int dy = endY - startY;

        // System.out.println(dx + " " + dy + " " + fromPath.toString());

        int sign;
        // x sans variation
        if (dx == 0) {
            sign = dy > 0 ? 1 : -1;

            // recuperer toutes les cases entre start et end
            for (int i = startY + (1 * sign); i < endY; i++) {
                if (i < 0)
                    return fromPath;
                Piece t = echiquier.pieces[i][endX];
                if (t != null)
                    fromPath.add(t);
            }

        }

        // y sans variation
        else if (dy == 0) {
            sign = dx > 0 ? 1 : -1;

            // recuperer toutes les cases entre start et end
            for (int i = startX + (1 * sign); i < endX; i++) {
                if (i < 0)
                    return fromPath;
                Piece t = echiquier.pieces[endY][i];
                if (t != null)
                    fromPath.add(t);

            }

        }

        return fromPath;
    }

    @Override
    public boolean isMovementValid(int startX, int startY, int endX, int endY, Echiquier echiquier) {
        // bornes
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
            return false;
        }

        // verifier si il n'y a bien aucune piece entre previous pos et new pos

        // System.out.println("Debug taille de path " +
        // getPathPieces(startX,startY,endX,endY,echiquier).size());
        if (!getPathPieces(startX, startY, endX, endY, echiquier).isEmpty())
            return false;

        int dx = endX - startX;
        int dy = endY - startY;

        return dx == 0 ^ dy == 0;
    }

    protected String getSymbol() {
        return this.symbol[color];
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
