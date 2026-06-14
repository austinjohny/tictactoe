package Models;

public abstract class Player {
    private String name;
    private PlayerType type;
    private Symbol symbol;

    public Player(String name, PlayerType type, Symbol symbol) {
        this.name = name;
        this.type = type;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public PlayerType getType() {
        return type;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public abstract Move makeMove(Board board);
}
