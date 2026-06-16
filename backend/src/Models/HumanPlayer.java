package Models;

import java.util.Scanner;

public class HumanPlayer extends Player{
    public HumanPlayer(String name, PlayerType type, Symbol symbol) {
        super(name, type, symbol);
    }

    @Override
    public Move makeMove(Board board) {
        System.out.println("Player " + getName()+ ":" + getSymbol().getSymbol() + ", enter your move (row and column): ");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        // validate the move by checking the cell exists and is empty
        if(x < 0 || x >= board.getSize() || y < 0 || y >= board.getSize()) {
            System.out.println("Invalid move. Please try again.");
            return makeMove(board);
        }
        if(board.getCell(x, y).getSymbol() != null) {
            System.out.println("Cell is already occupied. Please try again.");
            return makeMove(board);
        }

        // update the board with the players symbol
        board.setCell(x, y, getSymbol());
        // create and return a new Move object with the position and symbol
        return new Move(board.getCell(x, y), getSymbol());
    }
}
