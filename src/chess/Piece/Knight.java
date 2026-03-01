package chess.Piece;

import chess.Board.Position;

public class Knight extends Piece{

    private final String knight;

    public String getPiece() {
        return knight;
    }

    public Knight(String color, Position a) {
        super(color, a);
        if(color == "b"){
            this.knight = "♘";
        } else {
            this.knight = "♞";
        }
    }

    @Override
    public boolean isLegalMove(Position b) {
        if (a.getRow() == b.getRow() && a.getCol() == b.getCol()) return false;

        int rowDiff = Math.abs(a.getRow() - b.getRow());
        int colDiff = Math.abs(a.getCol() - b.getCol());


        if ((rowDiff == 2 && colDiff == 1) ||(rowDiff == 1 && colDiff == 2)) {
            if (color == "w" && rowDiff - colDiff < 0){
                return true;
            } else if(color == "b"  && rowDiff - colDiff > 0){
                return true;
            }
        }
        return false;
    }
}
