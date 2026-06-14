package Models;

public class Board {
    private final Cell[][] cells;
    private final int size;

    public Board(int size) {
        this.size = size;
        cells = new Cell[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                cells[i][j] = new Cell(i, j);
            }
        }
    }

    public int getSize() {
        return size;
    }

    public Cell getCell(int x, int y) {
        return cells[x][y];
    }

    public void setCell(int x, int y, Symbol symbol) {
        cells[x][y].setSymbol(symbol);
    }

    public void clearCell(int x, int y) {
        cells[x][y].clear();
    }

    public void showBoard(){
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Symbol symbol = cells[i][j].getSymbol();
                if (symbol != null) {
                    System.out.print("|" + symbol.getSymbol() + "|");
                } else {
                    System.out.print("| |");
                }
            }
            System.out.println();
        }
    }
}
