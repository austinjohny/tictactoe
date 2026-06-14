package Controllers;

import Models.*;
import Validations.ValidatePlayer;

import java.util.List;
import java.util.Scanner;

public class GameController {
    // client will provide users players, board size, and number of players
    // GameController will validate the input and initialize the game accordingly

    public void initGame(List<Player> players, int boardSize) {
        System.out.println("Welcome to the Game!");

        // validate the players input
        players.forEach(player -> {
            if(ValidatePlayer.validatePlayers(player.getName(), player.getSymbol().getSymbol(), player.getType().toString())){
                System.out.println("Player " + player.getName() + " is valid.");
            } else {
                System.out.println("Player " + player.getName() + " is not valid.");
                System.out.println("Player name should be non-empty.\n Player symbol should be non-empty and unique.\n Player type should be either HUMAN or BOT.\n");
                System.exit(0);
            }
        });
        // validate the board size input
        if(boardSize < 3) {
            System.out.println("Board size should be at least 3. Please provide valid input.");
            System.exit(0);
        }
        // initialize the game with the validated input
        Game game = Game.getBuilder().
                setBoardSize(boardSize).
                setPlayers(players).
                setWinningStrategies(List.of(WinningStrategies.ROW, WinningStrategies.COL)).
                build();
        // start the game loop
        game.startGame();
    }
}
