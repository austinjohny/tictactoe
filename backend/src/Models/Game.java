package Models;

import Strategies.WinningStrategy.WinningStrategy;
import Strategies.WinningStrategy.WinningStrategyFactory;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;
    private State gameState;
    private List<Move> movesHistory;
    private List<WinningStrategies> winningStrategies;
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

    public void startGame() {
        while(gameState == State.IN_PROGRESS) {
            Player currentPlayer = players.get(currentPlayerIndex);
            Move move = currentPlayer.makeMove(board);
            this.addMove(move);

            // display the board after each move
            board.showBoard();

            for(WinningStrategies strategy : winningStrategies) {
                winningStrategy = WinningStrategyFactory.getWinningStrategy(strategy);
                if(winningStrategy.checkWinner(board, move)) {
                    gameState = State.SUCCESS;
                    System.out.println("Player " + currentPlayer.getName() + " wins!");
                    return;
                }
            }

            if(movesHistory.size() == board.getSize() * board.getSize()) {
                gameState = State.DRAW;
                System.out.println("Game is a draw!");
                return;
            }

            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        }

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
