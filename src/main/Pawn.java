package main;

public class Pawn extends Piece{

    public Pawn(String color) {

        super("pawn",color);
    }

    protected String getSymbol() {
        return this.symbol;
    }
    
}
