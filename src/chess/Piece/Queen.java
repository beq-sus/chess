package chess.Piece;

import chess.Board.Position;

public class Queen extends Piece{

    private final String queen;

    public String getPiece() {
        return queen;
    }

    public Queen(String color, Position a) {
        super(color, a);
        if(color == "b"){
            this.queen = "♕";
        } else {
            this.queen = "♛";
        }
    }

    @Override
    public boolean isLegalMove(Position b) {
        if (a.getRow() == b.getRow() && a.getCol() == b.getCol()) return false;

        int rowDiff = Math.abs(a.getRow() - b.getRow());
        int colDiff = Math.abs(a.getCol() - b.getCol());

        return a.getRow() == b.getRow() || a.getCol() == b.getCol() || rowDiff == colDiff;
    }
}
