package Models;

import Strategies.WinningStrategy.WinningStrategy;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final Board board;
    private final List<Player> players;
    private State gameState;
    private final List<Move> movesHistory;
    private final List<WinningStrategies> winningStrategies;
    private WinningStrategy winningStrategy;
    private int currentPlayerIndex;

    private Game(GameBuilder gameBuilder){
        this.board = gameBuilder.board;
        this.players = gameBuilder.players;
        this.gameState = State.IN_PROGRESS;
        this.movesHistory = new ArrayList<>();
        this.winningStrategies = gameBuilder.winningStrategies;
        this.currentPlayerIndex = (int)(Math.random() * players.size());
        board.showBoard();
    }

    public Board getBoard() {
        return board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public State getGameState() {
        return gameState;
    }

    public void setGameState(State state) {
        gameState = state;
    }

    public List<Move> getMovesHistory() {
        return movesHistory;
    }

    public void addMove(Move move) {
        movesHistory.add(move);
    }

    public void removeMove(Move move) {
        movesHistory.remove(move);
    }

    public List<WinningStrategies> getWinningStrategies() {
        return winningStrategies;
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public static GameBuilder getBuilder() {
        return new GameBuilder();
    }

    public static class GameBuilder{
        private Board board;
        private List<Player> players;
        private List<WinningStrategies> winningStrategies;

        public GameBuilder setBoardSize(int size) {
            this.board = new Board(size);
            return this;
        }

        public GameBuilder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public GameBuilder setWinningStrategies(List<WinningStrategies> winningStrategies) {
            this.winningStrategies = winningStrategies;
            return this;
        }

        public Game build() {
            return new Game(this);
        }
    }
}
