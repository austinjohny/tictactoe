package Services;

import Models.Game;
import Models.Move;
import Models.Player;
import Models.WinningStrategies;

import java.util.List;

public interface GameService {
    Game initGame(List<Player> players, int boardSize, List<WinningStrategies> winningStrategies);
    void startGame(Game game);
    boolean declareWinner(Game game, Move move, Player currentPlayer);
    boolean declareDraw(Game game);
}
