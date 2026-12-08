package com.Poc;

import java.util.Scanner;

public class Tic_Tac_Toe {
	 static char[][] board = new char[3][3];
	    static char player = 'X';
	    static Scanner scanner = new Scanner(System.in);

	    public static void main(String[] args) {

	        // Initialize the board
	        for (int i = 0; i < board.length; i++) {
	            for (int j = 0; j < board[i].length; j++) {
	                board[i][j] = ' ';
	            }
	        }

	        System.out.println("Start Game!");

	        while (true) {

	            printBoard();

	            System.out.println(player + "'s Turn!");
	            System.out.println("Please choose row (0-2)");

	            int row = scanner.nextInt();

	            System.out.println("Please choose col (0-2)");

	            int col = scanner.nextInt();

	            // Validate the player's move
	            if (row < 0 || row > 2 ||
	                col < 0 || col > 2 ||
	                board[row][col] != ' ') {

	                System.out.println(
	                    "Invalid move! Please choose again."
	                );
	                continue;
	            }

	            board[row][col] = player;

	            // Check winner
	            if (checkWinner()) {
	                System.out.println(player + " is Winner!");
	                printBoard();
	                break;
	            }

	            // Check draw
	            if (isBoardFull()) {
	                System.out.println("Game is a Draw!");
	                printBoard();
	                break;
	            }

	            // Switch players
	            player = (player == 'X') ? 'O' : 'X';
	        }

	        scanner.close();
	    }

	    // Check whether the board is full
	    private static boolean isBoardFull() {

	        for (int i = 0; i < board.length; i++) {
	            for (int j = 0; j < board[i].length; j++) {

	                if (board[i][j] == ' ') {
	                    return false;
	                }
	            }
	        }

	        return true;
	    }

	    // Check winning combinations
	    private static boolean checkWinner() {

	        // Check rows
	        for (int i = 0; i < board.length; i++) {

	            if (board[i][0] == player &&
	                board[i][1] == player &&
	                board[i][2] == player) {

	                return true;
	            }
	        }

	        // Check columns
	        for (int i = 0; i < board.length; i++) {

	            if (board[0][i] == player &&
	                board[1][i] == player &&
	                board[2][i] == player) {

	                return true;
	            }
	        }

	        // Check diagonal
	        if (board[0][0] == player &&
	            board[1][1] == player &&
	            board[2][2] == player) {

	            return true;
	        }

	        // Check opposite diagonal
	        if (board[0][2] == player &&
	            board[1][1] == player &&
	            board[2][0] == player) {

	            return true;
	        }

	        return false;
	    }

	    // Display the game board
	    private static void printBoard() {

	        System.out.println("-------------");

	        for (int i = 0; i < board.length; i++) {

	            System.out.print("| ");

	            for (int j = 0; j < board[i].length; j++) {

	                System.out.print(board[i][j] + " | ");
	            }

	            System.out.println();
	            System.out.println("-------------");
	        }
	    }

}
