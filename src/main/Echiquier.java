package main;

public class Echiquier {
    
    public Piece[][] pieces;
    
    public Echiquier() {
        this.pieces = new Piece[8][8];
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        // sb.append("  +------------------------+\n");
        sb.append("    a b c d e f g h\n");
        for (int row = 7; row >= 0; row--) {
            sb.append(row + 1).append(" | ");
            for (int col = 0; col < 8; col++) {
                Piece piece = pieces[row][col];
                if (piece != null) {
                    sb.append(""+piece.getSymbol()).append(" ");
                } else {
                    sb.append(". ");
                }
            }
            
            sb.append("| ").append(row + 1).append("\n");
        }
        sb.append("    a b c d e f g h\n");
        // sb.append("  +------------------------+\n");
        return sb.toString();
    }


    public static void main(String[] args) {
        Echiquier ech = new Echiquier();
        ech.pieces = new Piece[8][8];
        ech.pieces[0][0] = new Pion("white");
        ech.pieces[1][0] = new Pion("black");
        ech.pieces[3][4] = new Pion("white");

        System.out.println(ech.toString());

        System.out.println(ech.getPiece('e', 4).color);
    }

    public Piece getPiece(char x, int y){
        int int_x = ((int)x - ((int)'a'));
        y--;
        return pieces[y][int_x];
    }
}
