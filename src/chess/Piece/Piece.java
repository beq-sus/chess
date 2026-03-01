package chess.Piece;

import chess.Board.Position;

public abstract class Piece {
    String color;
    Position a;

    public Piece(String color, Position a) {
        this.color = color;
        this.a = a;
    }

    public abstract boolean isLegalMove(Position b);

    public abstract String getPiece();

    public Position getPos(){
        return a;
    };

    public String getColor(){
        return color;
    }

    public void setPos(Position a){
        this.a = a;
    }
}
