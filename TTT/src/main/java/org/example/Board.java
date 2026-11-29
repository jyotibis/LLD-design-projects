package org.example;

import org.example.enums.CellType;
import org.example.enums.PlayerKind;
import org.example.enums.PlayerType;

import java.util.ArrayList;
import java.util.List;

public class Board {

    private List<List<CellType>> boardGame;

    public Board() {
        int n = 3;
        boardGame = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            List<CellType> row = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                row.add(CellType.EMPTY);
            }

            boardGame.add(row);
        }
    }

    public void printBoard() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {
                System.out.print(boardGame.get(i).get(j));

                if (j < 2) {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println("---------");
            }
        }
    }

    public boolean isValidMove(Move move)
    {
        int row  = move.getRow();
        int col = move.getCol();

        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            return false;
        }

        return boardGame.get(row).get(col) == CellType.EMPTY;
    }

    public void makeMove(Move move)
    {
        int row = move.getRow();
        int col = move.getCol();
        boolean Valid = isValidMove(move);
        if(Valid)
        {
            PlayerKind playerKind = move.getPlayer().getPlayerKind();
            CellType cellType = CellType.valueOf(playerKind.name());
            boardGame.get(row).set(col,cellType);
        }

    }

    public boolean checkWinner(CellType symbol) {
        // horizontal
        for (int i = 0; i < 3; i++) {
            int count = 0;
            for (int j = 0; j < 3; j++) {
                if (boardGame.get(i).get(j) == symbol) {
                    count++;
                }
            }
            if (count == 3)
                return true;
        }
        //vertical
        for (int i = 0; i < 3; i++) {
            int count = 0;
            for (int j = 0; j < 3; j++) {
                if (boardGame.get(j).get(i) == symbol) {
                    count++;
                }
            }
            if (count == 3)
                return true;
        }
        // digonal
        if (boardGame.get(0).get(0) == symbol &&
                boardGame.get(1).get(1) == symbol &&
                boardGame.get(2).get(2) == symbol) {
            return true;
        }

       // Anti-diagonal
        if (boardGame.get(0).get(2) == symbol &&
                boardGame.get(1).get(1) == symbol &&
                boardGame.get(2).get(0) == symbol) {
            return true;
        }

        return false;
    }

    public boolean isDraw()
    {
        for(int i =0;i<3;i++)
        {
            for(int j = 0; j<3 ; j++)
            {
                if(boardGame.get(i).get(j) == CellType.EMPTY)
                {
                    return false;
                }
            }
        }
        return true;
    }

}