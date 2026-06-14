package Strategies.WinningStrategy;

import Models.Board;
import Models.Cell;
import Models.Move;
import Models.Symbol;

import java.util.HashMap;

public class ColWinningStrategy implements WinningStrategy{
    private static HashMap<Integer, HashMap<Symbol, Integer>> cols = new HashMap<>();
    @Override
    public boolean checkWinner(Board board, Move move) {
        Symbol symbol = move.getSymbol();
        Cell position = move.getPositions();
        int y = position.getCol();

        if(cols.containsKey(y)){
            HashMap<Symbol, Integer> colCount = cols.get(y);
            if(colCount.containsKey(symbol)){
                int count = colCount.get(symbol) + 1;
                if(count == board.getSize()){
                    return true;
                }
                colCount.put(symbol, count);
            }
            else{
                colCount.put(symbol, 1);
            }
        }
        else{
            HashMap<Symbol, Integer> colCount = new HashMap<>();
            colCount.put(symbol, 1);
            cols.put(y, colCount);
        }
        return false;
    }
}
