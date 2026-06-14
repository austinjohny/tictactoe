package Strategies.BotStrategy;

import Models.Difficulty;

public class BotStrategyFactory {
    public static BotStrategy createBotStrategy(Difficulty difficulty) {
        if(difficulty.equals(Difficulty.EASY))
            return new EasyStrategy();
        else if(difficulty.equals(Difficulty.MEDIUM))
            return new MediumStrategy();
        else if(difficulty.equals(Difficulty.HARD))
            return new HardStrategy();
        else
            throw new IllegalArgumentException("Invalid difficulty level");
    }
}
