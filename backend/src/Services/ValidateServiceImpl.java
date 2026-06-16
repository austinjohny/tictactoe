package Services;

import Models.Player;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class ValidateServiceImpl implements ValidateService{
    private HashMap<String, Integer> playerNames = new HashMap<>();
    private HashSet<String> playerSymbols = new HashSet<>();
    @Override
    public boolean validatePlayers(List<Player> players) {
        for(Player player : players) {
            String playerName = player.getName();
            String playerSymbol = player.getSymbol().getSymbol();
            String playerType = player.getType().toString();
            if (playerName == null || playerName.isEmpty() || playerSymbol == null || playerSymbol.isEmpty() || playerType == null || playerType.isEmpty()) {
                throw new RuntimeException("Player name should be non-empty.\n Player symbol should be non-empty and unique.\n Player type should be either HUMAN or BOT.\n");
            }
            if (!(playerType.equalsIgnoreCase("HUMAN") || playerType.equalsIgnoreCase("BOT"))) {
                throw new RuntimeException("Player type should be either HUMAN or BOT.\n");
            }
            if (playerSymbols.contains(playerSymbol)) {
                throw new RuntimeException("Player symbol should be unique.\n");
            }
            if (playerNames.containsKey(playerName)) {
                playerNames.put(playerName, playerNames.get(playerName) + 1);
            } else {
                playerNames.put(playerName, 1);
            }
            playerSymbols.add(playerSymbol);
        }
        return true;
    }

    @Override
    public boolean validateBoardSize(int boardSize) {
        if(boardSize < 3) {
            throw new RuntimeException("Board size should be at least 3. Please provide valid input.");
        }
        return true;
    }
}
