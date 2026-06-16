package Services;

import Models.Player;

import java.util.List;

public interface ValidateService {
    boolean validatePlayers(List<Player> playerList);
    boolean validateBoardSize(int boardSize);
}
