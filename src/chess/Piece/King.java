package chess.Piece;

import chess.Board.Position;

public class King extends Piece{
    private final String king;

    public String getPiece() {
        return king;
    }

    public King(String color, Position a) {
        super(color, a);
        if(color == "b"){
            this.king = "♔";
        } else {
            this.king = "♚";
        }
    }

    @Override
    public boolean isLegalMove(Position b) {
        if (a.getRow() == b.getRow() && a.getCol() == b.getCol()) return false;

        int rowDiff = Math.abs(a.getRow() - b.getRow());
        int colDiff = Math.abs(a.getCol() - b.getCol());

        return rowDiff <= 1 && colDiff <= 1;
    }
}
