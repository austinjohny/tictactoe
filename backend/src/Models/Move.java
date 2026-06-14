package Models;

public class Move {
    private Cell positions;
    private Symbol symbol;

    public Move(Cell position, Symbol symbol) {
        this.positions = position;
        this.symbol = symbol;
    }

    public Cell getPositions() {
        return positions;
    }

    public Symbol getSymbol() {
        return symbol;
    }
}
