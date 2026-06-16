package Services;


import Models.*;
import Strategies.WinningStrategy.WinningStrategy;
import Strategies.WinningStrategy.WinningStrategyFactory;

import java.util.List;

public class GameServiceImpl implements GameService {
    @Override
    public Game initGame(List<Player> players, int boardSize, List<WinningStrategies> winningStrategies) {
        return Game.getBuilder().
                setBoardSize(boardSize).
                setPlayers(players).
                setWinningStrategies(winningStrategies).
                build();
    }

    @Override
    public void startGame(Game game) {
        int currentPlayerIndex = game.getCurrentPlayerIndex();
        while (game.getGameState().equals(State.IN_PROGRESS)) {
            List<Player> players = game.getPlayers();
            Board board = game.getBoard();
            Player currentPlayer = players.get(currentPlayerIndex);
            Move move = currentPlayer.makeMove(board);
            game.addMove(move);

            // display the board after each move
            board.showBoard();

            // check if the current player has won the game
            boolean winnerStatus = declareWinner(game, move, currentPlayer);
            boolean drawStatus = declareDraw(game);

            if(winnerStatus || drawStatus){
                break;
            }

            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        }

    }

    public boolean declareWinner(Game game, Move move, Player currentPlayer){
        List<WinningStrategies> winningStrategies = game.getWinningStrategies();
        Board board = game.getBoard();
        for (WinningStrategies strategy : winningStrategies) {
                WinningStrategy winningStrategy = WinningStrategyFactory.getWinningStrategy(strategy);
                if (winningStrategy.checkWinner(board, move)) {
                    game.setGameState(State.SUCCESS);
                    System.out.println("Player " + currentPlayer.getName() + " wins!");
                    return true;
                }
        }
        return false;
    }

    public boolean declareDraw(Game game){
        if (game.getMovesHistory().size() == game.getBoard().getSize() * game.getBoard().getSize()) {
            game.setGameState(State.DRAW);
            System.out.println("Game is a draw!");
            return true;
        }
        return false;
    }
}
