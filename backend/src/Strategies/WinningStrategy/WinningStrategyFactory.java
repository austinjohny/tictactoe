package Strategies.WinningStrategy;

import Models.WinningStrategies;

public class WinningStrategyFactory {
    public static WinningStrategy getWinningStrategy(WinningStrategies winningStrategy) {
        switch (winningStrategy) {
            case ROW:
                return RowWinningStrategy.getInstance();
            case COL:
                return ColWinningStrategy.getInstance();
            default:
                throw new IllegalArgumentException("Invalid winning strategy");
        }
    }
}
