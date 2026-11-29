package org.example;

import org.example.enums.*;

public class Game {

        private Board board;
        private Player player1;
        private Player player2;
        private Player currentPlayer;
        private StateType stateType;
        private TurnType turnType;

        public Game(Player player1, Player player2)
        {
            this.player1 = player1;
            this.player2 = player2;
            this.board = new Board();
            this.currentPlayer = player1;
            this.stateType = StateType.IN_PROGRESS;
        }

       public void switchTurn()
       {
         if(turnType == TurnType.HUMAN_TURN )
         {
             currentPlayer = player2;
         }
         else
         {
             currentPlayer = player1;
         }
       }
    public void playMove(int row, int col)
    {
        if (stateType != StateType.IN_PROGRESS) {
            System.out.println("Game has already ended!");
            return;
        }
        Move move = new Move(currentPlayer,row,col);
        boolean valid = board.isValidMove(move);
        if(!valid)
        {
            System.out.println("Invalid move! Try again.");
            return;
        }
        board.makeMove(move);
        PlayerKind playerkind = currentPlayer.getPlayerKind();
        CellType cellType = CellType.valueOf(playerkind.name());
        boolean validCell = board.checkWinner(cellType);
        if(validCell)
        {
           if(playerkind == PlayerKind.X)
           {
               stateType = StateType.X_WIN;
           }
           else
               stateType = StateType.O_WIN;
           System.out.println("Winner is: " + currentPlayer.getName());
           return;
        }
        if(board.isDraw())
        {
            stateType = StateType.TIE;
            System.out.println("Match is draw!!");
            return;
        }

            switchTurn();

    }
    public boolean isGameOver() {
        return stateType != StateType.IN_PROGRESS;
    }

    public String getCurrentPlayerName() {
        return currentPlayer.getName();
    }

    public void printBoard() {
        board.printBoard();
    }
}
