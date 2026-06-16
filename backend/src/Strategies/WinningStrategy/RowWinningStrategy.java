package Strategies.WinningStrategy;

import Models.Board;
import Models.Cell;
import Models.Move;
import Models.Symbol;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RowWinningStrategy implements WinningStrategy{
    private HashMap<Integer, HashMap<Symbol, Integer>> rows = new HashMap<>();
    private static volatile RowWinningStrategy instance = null;
    private RowWinningStrategy(){}

    public static RowWinningStrategy getInstance(){
        if(instance == null){
            synchronized (RowWinningStrategy.class){
                if(instance == null){
                    instance = new RowWinningStrategy();
                }
            }
        }
        return instance;
    }
    @Override
    public boolean checkWinner(Board board, Move move) {
        Symbol symbol = move.getSymbol();
        Cell position = move.getPositions();
        int x = position.getRow();

        if(rows.containsKey(x)){
            HashMap<Symbol, Integer> rowCount = rows.get(x);
            if(rowCount.containsKey(symbol)){
                int count = rowCount.get(symbol) + 1;
                if(count == board.getSize()){
                    return true;
                }
                rowCount.put(symbol, count);
            }
            else{
                rowCount.put(symbol, 1);
            }
        }
        else{
            HashMap<Symbol, Integer> rowCount = new HashMap<>();
            rowCount.put(symbol, 1);
            rows.put(x, rowCount);
        }
        return false;
    }
}
