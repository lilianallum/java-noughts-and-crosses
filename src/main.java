import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);
    static char nought = 'O';
    static char cross = 'X';
    static char blank = ' ';

    public static void main(String[] args) {
        System.out.println("Noughts and Crosses");
        char[][] grid = setUpBoard();
        printGrid(grid);
        int[][] numberGrid = new int[3][3];
        int startPlayer = chooseWhoStarts();
        if (startPlayer == 1) {
            playerStarts(grid, numberGrid);
        } else {
            robotStarts(grid, numberGrid);
        }
    }

    static char[][] setUpBoard() {
        // sets up a 3x3 grid
        char[][] setUpGrid = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                setUpGrid[j][i] = blank;
            }
        }
        return setUpGrid;
    }

    static void printGrid(char[][] grid) {
        /*
        Prints out the 2D array grid in the 3x3 format
        Adds grid lines and numbers to mark rows and columns
         */
        System.out.println("Here is the current grid");
        System.out.println(" 0 1 2");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("|");
                System.out.print(grid[j][i]);
            }
            System.out.print("| " + i);
            System.out.println(" ");
        }
    }

    static int chooseWhoStarts() {
        // randomly picks 0 or 1 to choose player or robot starts
        Random RandomInt = new Random();
        return RandomInt.nextInt(2);
    }

    static void playerStarts(char[][] grid, int[][] numberGrid) {
        // rotates between player and robot move
        System.out.println("Player Starts. Player is X ");
        boolean gameWon = false;
        while (!gameWon) {
            printGrid(grid);
            playerMakeMove(grid, numberGrid);
            gameWon = checkGameWon(numberGrid);
            if (gameWon) {
                break;
            }
            robotMakeMove(grid, numberGrid);
            gameWon = checkGameWon(numberGrid);
        }
    }

    static void robotStarts(char[][] grid, int[][] numberGrid) {
        //rotates between robot and player move
        System.out.println("Robot Starts. Player is X ");
        boolean gameWon = false;
        while (!gameWon) {
            robotMakeMove(grid, numberGrid);
            printGrid(grid);
            gameWon = checkGameWon(numberGrid);
            if (gameWon) {
                break;
            }
            playerMakeMove(grid, numberGrid);
            gameWon = checkGameWon(numberGrid);
        }
    }

    static boolean checkGameWon(int[][] numberGrid) {
        /*
        To check who wins, this procedure makes use of a second 3x3 grid where Os are -1 and Xs are 1
        This means if 3 are in a row it will equal -3 for a robot and 3 for the player
        This adds up each row, column and diagonal and if a total of 3 or -3 is found the program will end
        and a message saying who one is displayed
         */
        boolean gameWon = false;
        int leftColumn = 0;
        int middleColumn = 0;
        int rightColumn = 0;
        int topRow = 0;
        int middleRow = 0;
        int bottomRow = 0;
        int positiveDiagonal = 0;
        int negativeDiagonal = 0;
        int j = 2;
        for (int i = 0; i < 3; i++) {
            leftColumn = leftColumn + numberGrid[0][i];
            middleColumn = middleColumn + numberGrid[1][i];
            rightColumn = rightColumn + numberGrid[2][i];
            topRow = topRow + numberGrid[i][0];
            middleRow = middleRow + numberGrid[i][1];
            bottomRow = bottomRow + numberGrid[i][2];
            positiveDiagonal = positiveDiagonal + numberGrid[i][i];
            negativeDiagonal = negativeDiagonal + numberGrid[i][j];
            j--;
        }
        if (leftColumn == 3 || middleColumn == 3 || rightColumn == 3 || topRow == 3 || middleRow == 3 || bottomRow == 3 || positiveDiagonal == 3 || negativeDiagonal == 3) {
            gameWon = true;
            System.out.println("You won");
        } else if (leftColumn == -3 || middleColumn == -3 || rightColumn == -3 || topRow == -3 || middleRow == -3 || bottomRow == -3 || positiveDiagonal == -3 || negativeDiagonal == -3) {
            gameWon = true;
            System.out.println("You lost");
        }
        return gameWon;
    }

    static void playerMakeMove(char[][] grid, int[][] numberGrid) {
        /*
        Asks user for a row and column, checks it is valid.
        Places their move in chosen square and prints the grid
         */
        System.out.println("Your turn");
        boolean validPlacement = false;
        int row = 0;
        int column = 0;
        while (!validPlacement) {
            try {
                System.out.println("Enter the row:");
                row = scan.nextInt();
                System.out.println("Enter the column");
                column = scan.nextInt();
                if (row < 0 || row > 2) {
                    System.out.println("Invalid row");
                } else if (column < 0 || column > 2) {
                    System.out.println("Invalid column");
                } else if (grid[column][row] != blank) {
                    System.out.println("Sorry that space is full");
                } else {
                    validPlacement = true;
                }
            } catch (Exception e){
                System.out.println("Invalid value entered");
                scan.nextLine();
            }
        }
        grid[column][row] = cross;
        numberGrid[column][row] = 1;
        printGrid(grid);
    }

    static void robotMakeMove(char[][] grid, int[][] numberGrid) {
        // random square chosen and robot move placed there.
        System.out.println("Robots turn");
        boolean validMove = false;
        Random RandomInt = new Random();
        while (!validMove) {
            int row = RandomInt.nextInt(3);
            int column = RandomInt.nextInt(3);
            if (grid[column][row] == blank) {
                validMove = true;
                grid[column][row] = nought;
                numberGrid[column][row] = -1;
            }
        }
    }
}
