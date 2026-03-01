package chess.Piece;

import chess.Board.Position;

public class Bishop extends Piece{
    private final String bishop;

    public String getPiece() {
        return bishop;
    }

    public Bishop(String color, Position a) {
        super(color, a);
        if(color == "b"){
            this.bishop = "♗";
        } else {
            this.bishop = "♝";
        }
    }


    @Override
    public boolean isLegalMove(Position b) {
        if (a.getRow() == b.getRow() && a.getCol() == b.getCol()) return false;

        int rowDiff = Math.abs(a.getRow() - b.getRow());
        int colDiff = Math.abs(a.getCol() - b.getCol());

        return rowDiff == colDiff;
    }
}
