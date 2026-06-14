package Models;

import Strategies.BotStrategy.BotStrategy;
import Strategies.BotStrategy.BotStrategyFactory;

public class BotPlayer extends Player{
    private Difficulty difficulty;
    private BotStrategy strategy;

    public BotPlayer(String name, PlayerType type, Symbol symbol, Difficulty difficulty) {
        super(name, type, symbol);
        this.difficulty = difficulty;
        this.strategy = BotStrategyFactory.createBotStrategy(difficulty); // Strategy will be set based on difficulty
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.strategy = BotStrategyFactory.createBotStrategy(difficulty);
    }

    @Override
    public Move makeMove(Board board) {
        return null;
    }
}
