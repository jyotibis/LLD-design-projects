package org.example;

import org.example.enums.PlayerKind;
import org.example.enums.PlayerType;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Player player1 = new Player("Jyoti", PlayerKind.X, PlayerType.HUMAN);
        Player player2 = new Player("Computer",PlayerKind.O,PlayerType.COMPUTER);

        Game game = new Game(player1,player2);
        while (!game.isGameOver()) {

            game.printBoard();

            System.out.println(game.getCurrentPlayerName() + "'s turn");

            System.out.print("Enter row (0-2): ");
            int row = sc.nextInt();

            System.out.print("Enter column (0-2): ");
            int col = sc.nextInt();

            game.playMove(row, col);
        }

        game.printBoard();
        sc.close();


    }
}
