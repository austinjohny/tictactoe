package Validations;

import java.util.HashMap;
import java.util.HashSet;

public class ValidatePlayer {
    private static HashMap<String, Integer> playerNames = new HashMap<>();
    private static HashSet<String> playerSymbols = new HashSet<>();

    public static boolean validatePlayers(String playerName, String playerSymbol, String playerType){
        if(playerName == null || playerName.isEmpty() || playerSymbol == null || playerSymbol.isEmpty() || playerType == null || playerType.isEmpty()){
            return false;
        }
        if(!(playerType.equalsIgnoreCase("HUMAN") || playerType.equalsIgnoreCase("BOT"))){
            return false;
        }
        if(playerSymbols.contains(playerSymbol)){
            return false;
        }
        if(playerNames.containsKey(playerName)){
            playerNames.put(playerName, playerNames.get(playerName) + 1);
        }
        else{
            playerNames.put(playerName, 1);
        }
        playerSymbols.add(playerSymbol);
        return true;
    }
}
