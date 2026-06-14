import Controllers.GameController;
import Models.HumanPlayer;
import Models.Player;
import Models.PlayerType;
import Models.Symbol;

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

        GameController controller = new GameController();
        controller.initGame(players, boardSize);

        // todo : add more winning strategies and test the game with different winning strategies
        // todo : add bot player and test the game with bot player
        // todo : add undo feature and test the game with undo feature
    }
}