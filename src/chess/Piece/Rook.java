package chess.Piece;

import chess.Board.Grid;
import chess.Board.Position;

public class Rook extends Piece {

    private final String rook;

    public String getPiece() {
        return rook;
    }

    public Rook(String color, Position a) {
        super(color, a);
        if(color == "b"){
            this.rook = "♖";
        } else {
            this.rook = "♜";
        }
    }

    @Override
    public boolean isLegalMove(Position b) {
        if (a.getRow() == b.getRow() && a.getCol() == b.getCol()) return false;
        if (a.getRow() != b.getRow() && a.getCol() != b.getCol()) return false;
        Piece[][] board = Grid.getBoard();

        int fc = a.getCol(), fr = a.getRow();
        int tc = b.getCol(), tr = b.getRow();

        if(fr == tr){
            if(fc < tc){
                for (int i = fc + 1; i < tc; i++){
                    if (board[i][fr] != null)return false;
                }
            } else {
                for (int i = fc - 1; i > tc; i--){
                    if (board[i][fr] != null)return false;
                }
            }
        } else if (fc == tc){
            if(fr < tr){
                for (int i = fc + 1; i < tc; i++){
                    if (board[i][fr] != null)return false;
                }
            } else {
                for (int i = fc - 1; i > tc; i--){
                    if (board[i][fr] != null)return false;
                }
            }

        }

        if (board[tc][tr] == null || color != board[tc][tr].getColor()){
            return true;
        }


        return false;
    }
}
