import javax.swing.*;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input= new Scanner(System.in);
        String player;
        String computer;
        int rounds;
        int playerWins = 0;
        int computerWins = 0;
        int draws = 0;
        int currentPosition;

        // choose player and computer symbols
        while (true) {
            System.out.print("choose X or O: ");
            player = input.next().toUpperCase();
            if (player.equals("X") || player.equals("O"))
                break;
            System.out.println("please choose X or O only.");
        }

        if (player.equals("X"))
            computer = "O";
        else
            computer = "X";

        // choose number of rounds
        while (true) {
            try {
                System.out.print("how many rounds do you want choose(1-5)? ");
                rounds = input.nextInt();
                if (rounds < 1 || rounds > 5)
                    throw new Exception("rounds must be between 1 and 5 ");
                break;
            } catch (InputMismatchException e) {
                System.out.println("it should be a number");
                input.nextLine();
                System.out.print("how many rounds do you want choose(1-5)?");
                rounds  = input.nextInt();
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.print("how many rounds do you want choose(1-5)?");
                rounds  = input.nextInt();
            }
        }

        // Start the rounds(if a round is 3, the game will be harder by increased its size)
        for (int r = 1; r <= rounds; r++) {
            int size;
            if (r <= 2)
                size = 3;
            else
                size = 5;



            String[][] gameBoard = new String[size][size];
            fillBoard(gameBoard);

            System.out.println("Round " + r + " (" + size + " x " + size + ") ...." );
            displayBoard(gameBoard);

            while (true) {
                System.out.println("Player Turn (" + player + ") ...");
                currentPosition = playerTurn(gameBoard, input, player,size);
                displayBoard(gameBoard);

                if (winnerCheck(gameBoard, player,currentPosition,size)) {
                    System.out.println("Player is the winner in this Round");
                    playerWins++;
                    break;
                }
                if (isFull(gameBoard)) {
                    System.out.println("Draw!");
                    draws++;
                    break;
                }

                System.out.println("Computer Turn (" + computer + ") ...");
                currentPosition = computerTurn(gameBoard, computer,size);
                displayBoard(gameBoard);

                if (winnerCheck(gameBoard, computer,currentPosition,size)) {
                    System.out.println("Computer is the winner in this Round");
                    computerWins++;
                    break;
                }
                if (isFull(gameBoard)) {
                    System.out.println("Draw!");
                    draws++;
                    break;
                }
            }

            /*System.out.println("player wins: " + playerWins);
            System.out.println("computer wins: " + computerWins);
            System.out.println("draws: " + draws);*/
        }
        // final result
        System.out.println("++++++++ Final Points ++++++++");
        System.out.println("final player's points: " + playerWins);
        System.out.println("final computer's points: " + computerWins);
        System.out.println("draws points: " + draws);

        if (playerWins > computerWins)
            System.out.println("player wins the game :)");
        else if (computerWins > playerWins)
            System.out.println("computer wins the game :)");
        else
            System.out.println("the game is a draw :| ");

    }//end main

    // display gamBoard
    public static void displayBoard(String[][] board) {
        for (int i = 0; i < board.length; i++) {
            System.out.print("|");
            for (int j = 0; j < board.length; j++) {
                System.out.printf(" %2s |", board[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    // fill position of board starting from 1 based on its size
    public static void fillBoard(String[][] board) {
        int number = 1;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = String.valueOf(number);
                number++;
            }
        }
    }

    // check available position
    public static boolean availablePosition(String[][] board, int position,int size) {
        if (position < 1 || position > size * size)
            return false;
        String currentPosition = board[getRow(position, size)][getCol(position, size)];
        if (!currentPosition.equals("X") && !currentPosition.equals("O"))
            return true;
        else
            return false;
    }

    // player Turn
    public static int playerTurn(String[][] board, Scanner input, String player,int size) {
        while (true) {
            try {
                System.out.print("please choose position between 1 and " + (size * size) +" : ");
                int position = input.nextInt();
                if (position < 1 || position > size * size)
                    throw new Exception("position must be between 1 and " + (size * size));

                if (availablePosition(board, position,size)) {
                    board[getRow(position, size)][getCol(position, size)] = player;
                    //break;
                    return position;
                } else {
                    System.out.println("this position is taken");
                }
            } catch (InputMismatchException e) {
                System.out.println("it should be a number");
                input.nextLine();
                System.out.print("please choose position between 1 and " + (size * size) +" : ");
                int position = input.nextInt();
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.print("please choose position between 1 and " + (size * size) +" : ");
                int position = input.nextInt();
            }
        }
    }

    //computer Turn:
    public static int computerTurn(String[][] board, String computer, int size) {
        int position = (int) (Math.random() * size * size) + 1;
        while (true) {
            if (availablePosition(board, position,size)) {
                board[getRow(position, size)][getCol(position, size)] = computer;
                //break;
                return position;
            } else {
                position = (int) (Math.random() * size * size) + 1;
            }
        }
    }

    //check winner
    public static boolean winnerCheck(String[][] board, String a,int position,int size) {
        int row = getRow(position, size);
        int col = getCol(position, size);
        boolean winner = true;
        int count = 0;

        // horizontal
        for (int j = 0; j < size; j++) {
            if (board[row][j].equals(a))
                count++;
            else
                break;
        }
        if (count == size)
            return true;

        // vertical
        count = 0;
        for (int i = 0; i < size; i++) {
            if (board[i][col].equals(a))
                count++;
            else
                break;
        }
        if (count == size)
            return true;

        // diagonal 1:
        count = 0;
        if (row == col) {
            for (int i = 0; i < size; i++) {
                if (board[i][i].equals(a))
                    count++;
                else
                    break;
            }
            if (count == size)
                return true;
        }

        // diagonal2:
        count = 0;
        if (row + col == size - 1) {
            for (int i = 0; i < size; i++) {
                if (board[i][size - 1 - i].equals(a))
                    count++;
                else
                    break;
            }
            if (count == size)
                return true;
        }
        return false;
    }

    // Is full
    public static boolean isFull(String[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (!board[i][j].equals("X") && !board[i][j].equals("O"))
                    return false;
            }
        }
        return true;
    }

    // Row and column
    public static int getRow(int position, int size) {
        return (position - 1) / size;
    }

    public static int getCol(int position, int size) {
        return (position - 1) % size;
    }
}