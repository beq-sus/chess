package chess.Piece;

import chess.Board.Position;

public class Pawn extends Piece{
    private final String pawn;
    private boolean firstMove;

    public String getPiece() {
        return pawn;
    }

    public Pawn(String color, Position a) {
        super(color, a);
        if(color == "b"){
            this.pawn = "♙";
        } else {
            this.pawn = "♟";
        }
        firstMove = true;
    }


    @Override
    public boolean isLegalMove(Position b) {
        if (a.getRow() == b.getRow() && a.getCol() == b.getCol()) return false;

        int rowDiff = b.getRow() - a.getRow();
        int colDiff = b.getCol() - a.getCol();

        if (Math.abs(rowDiff) == 1 && Math.abs(colDiff) == 1){
            if (color == "w" && colDiff < 0){
                return true;
            } else if(color == "b"  && colDiff > 0){
                return true;
            }
        }


        if (rowDiff != 0)return false;

        if(Math.abs(colDiff) <= 2){
            if (firstMove && Math.abs(colDiff) == 2){
                firstMove = false;
                if (color == "w" && colDiff < 0){
                    return true;
                } else if(color == "b"  && colDiff > 0){
                    return true;
                }
            }else if (Math.abs(colDiff) == 1){
                firstMove = false;
                if (color == "w" && colDiff < 0){
                    return true;
                } else if(color == "b"  && colDiff > 0){
                    return true;
                }
            }
        }

        return false;
    }
}
