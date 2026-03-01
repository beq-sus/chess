package chess.Board;

public class Position {
    private int row;
    private int col;

    public Position(String s) {
        this.row = (int)s.charAt(0) - 97;
        this.col = 7 - ((int)s.charAt(1) - 49);
        if (this.row > 8)this.row = 7;
        if (this.col > 8)this.col = 7;
        if (this.row < 1)this.row = 0;
        if (this.col < 1)this.col = 0;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}
