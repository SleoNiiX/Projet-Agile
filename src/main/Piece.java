package main;

public abstract class Piece {
    

    //attr
    public String symbol;
    public String name;
    public String color;


    public Piece(String name, String color) {
        this.name = name;
        this.color = color;
        this.symbol = getProperSymbolFrom(name, color); // In ASCII Unicode
    }

    private String getProperSymbolFrom(String name, String color) {
        switch (name.toLowerCase()) {
            case "king":
                return color.equalsIgnoreCase("white") ? "♚" : "♔";
            case "queen":
                return color.equalsIgnoreCase("white") ? "♛" : "♕";
            case "rook":
                return color.equalsIgnoreCase("white") ? "♜" : "♖";
            case "bishop":
                return color.equalsIgnoreCase("white") ? "♝" : "♗";
            case "knight":
                return color.equalsIgnoreCase("white") ? "♞" : "♘";
            case "pawn":
                return color.equalsIgnoreCase("white") ? "♟" : "♙";
            default:
                return "?";
        }
    }


    

    public String getRepr() {return this.symbol;}

    protected abstract String getSymbol();;




}
