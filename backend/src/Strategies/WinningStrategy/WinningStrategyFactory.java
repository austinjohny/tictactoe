package Strategies.WinningStrategy;

import Models.WinningStrategies;

public class WinningStrategyFactory {
    public static WinningStrategy getWinningStrategy(WinningStrategies winningStrategy) {
        switch (winningStrategy) {
            case ROW:
                return new RowWinningStrategy();
            case COL:
                return new ColWinningStrategy();
            default:
                throw new IllegalArgumentException("Invalid winning strategy");
        }
    }
}
