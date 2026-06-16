package Controllers;

import Models.Game;
import Models.Player;
import Models.WinningStrategies;
import Services.GameService;
import Services.ValidateService;

import java.util.List;

public class GameController {
    private final ValidateService validateService;
    private final GameService gameService;
    private Game game;
    // client will provide users players, board size, and number of players
    // GameController will validate the input and initialize the game accordingly

    public GameController(ValidateService validateService, GameService gameService) {
        this.validateService = validateService;
        this.gameService = gameService;
    }

    public void initGame(List<Player> players, int boardSize, List<WinningStrategies> winningStrategies) {
        // validate the players input
        validateService.validatePlayers(players);
        // validate the board size input
       validateService.validateBoardSize(boardSize);
        // initialize the game with the validated input
        this.game = gameService.initGame(players, boardSize, winningStrategies);
        // start the game loop
    }

    public void startGame(){
        gameService.startGame(this.game);
    }
}
