package main;

public class Pion extends Piece{

    public Pion(String color) {

        super("bishop",color);
    }

    protected String getSymbol() {
        return this.symbol;
    }
    
}
