import Controllers.GameController;
import Models.*;
import Services.GameServiceImpl;
import Services.ValidateServiceImpl;

import java.util.ArrayList;
import java.util.List;

public class Client {
    public static void main(String[] args) {
        List<Player> players = new ArrayList<>();
        Player player1 = new HumanPlayer("Alice", PlayerType.HUMAN ,new Symbol("X"));
        Player player2 = new HumanPlayer("Bob", PlayerType.HUMAN ,new Symbol("O"));
        players.add(player1);
        players.add(player2);

        int boardSize = 3;

        List<WinningStrategies> winningStrategies = List.of(WinningStrategies.COL, WinningStrategies.ROW);

        GameController controller = new GameController(new ValidateServiceImpl(), new GameServiceImpl());
        controller.initGame(players, boardSize, winningStrategies);
        controller.startGame();

        // todo : add more winning strategies and test the game with different winning strategies
        // todo : add bot player and test the game with bot player
        // todo : add undo feature and test the game with undo feature
    }
}