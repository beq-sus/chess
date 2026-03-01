package chess.Board;

import chess.Piece.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Grid {
    private static Piece[][] board;
    private List<Piece> eatenBlack = new ArrayList<>();
    private List<Piece> eatenWhite = new ArrayList<>();

    {
        this.board = new Piece[8][8];

        board[0][0] = new Rook("b", new Position("a8"));
        board[0][7] = new Rook("b", new Position("h8"));
        board[0][1] = new Knight("b", new Position("b8"));
        board[0][6] = new Knight("b", new Position("g8"));
        board[0][2] = new Bishop("b", new Position("c8"));
        board[0][5] = new Bishop("b", new Position("f8"));
        board[0][3] = new Queen("b", new Position("d8"));
        board[0][4] = new King("b", new Position("e8"));
        for (int i = 0; i < 8; i++){
            board[1][i] = new Pawn("b", new Position((char) (i + 97) + "7"));
        }

        board[7][0] = new Rook("w", new Position("a1"));
        board[7][7] = new Rook("w", new Position("h1"));
        board[7][1] = new Knight("w", new Position("b1"));
        board[7][6] = new Knight("w", new Position("g1"));
        board[7][2] = new Bishop("w", new Position("c1"));
        board[7][5] = new Bishop("w", new Position("f1"));
        board[7][3] = new Queen("w", new Position("d1"));
        board[7][4] = new King("w", new Position("e1"));
        for (int i = 0; i < 8; i++){
            board[6][i] = new Pawn("w", new Position((char) (i + 97) + "2"));
        }
    }

    public void drawBoard(){
        int cnt = 8;
        for (Piece[] col : board){
            System.out.print(cnt-- + " ");
            for (Piece row : col){
                if (row == null){
                    System.out.print( "-" + "\u3000");
                } else {
                    System.out.print(row.getPiece() + " ");
                }
            }
            if (cnt == 7){
                System.out.print("    ");
                for (Piece i : eatenWhite){
                    System.out.print(i.getPiece() + " ");
                }
            }
            if (cnt == 0){
                System.out.print("    ");
                for (Piece i : eatenBlack){
                    System.out.print(i.getPiece() + " ");
                }
            }
            System.out.println();
        }
    }

    public void play(){
        Scanner scan = new Scanner(System.in);
        drawBoard();

        String currMove = "w";


        while(true){
            if(currMove == "w"){
                System.out.println("White to Move");
            } else {
                System.out.println("Black to Move");
            }

            String move = scan.nextLine();
            String[] pos = move.split(" ");

            Position from = new Position(pos[0]);
            Position to = new Position(pos[1]);

            int fc = from.getCol(), fr = from.getRow();
            int tc = to.getCol(), tr = to.getRow();

            boolean legal = board[fc][fr].isLegalMove(to) && board[fc][fr].getColor() == currMove;
            boolean empty = board[tc][tr] == null;


            if (legal) {
                if (!empty){
                    if(currMove == "w"){
                        eatenBlack.add(board[tc][tr]);
                    } else {
                        eatenWhite.add(board[tc][tr]);
                    }
                }
                board[tc][tr] = board[fc][fr];
                board[tc][tr].setPos(to);
                board[fc][fr] = null;

                currMove = (currMove == "w" ? "b" : "w");
            } else {
                System.out.println("wrong move, move again: ");
            }

            drawBoard();


        }

    }
    public static Piece[][] getBoard() {
        return board;
    }
    public static void setBoard(Piece[][] board) {
        Grid.board = board;
    }
}