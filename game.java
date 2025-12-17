import java.util.Scanner;
import java.util.ArrayList;

public class game extends grid {

    public static void main(String[] args) {

        //grid
        int[][] grid = new int[7][7];

        //variables
        boolean win;
        int tile[];
        int level = 0;
        int number;
        int lives = 3;
        int points = 0;
        int collectedPoints;

        //objects
        Scanner scanner = new Scanner(System.in);

        //start of app
        //ask user if they want to play
        System.out.print("play voltorb flip (y/n): ");
        String answer = scanner.nextLine();

        if(answer.equalsIgnoreCase("Y")) { //start game if they said yes
            do{ //set up grid
                level++;
                collectedPoints = points;
                win = false;
                points = 0;
                ArrayList<int[]> flippedTiles = new ArrayList<>();
                System.out.println("Level " + level + " start");
                int[] tilePattern = initializeGrid(grid, level);

                do{ //print grid and let user pick tile
                    printGrid(grid, flippedTiles);
                    tile = guessCell(scanner, flippedTiles);
                    number = checkGuess(tile, flippedTiles, grid, points);
                    points = updatePoints(number, points);
                    win = checkBoard(tilePattern, grid, flippedTiles);
                }while(number != 0 && win == false);  //end game if bomb is hit or they clear all x2s and x3s

                revealGrid(grid);   //reveal all tile numbers
                if(win == true) {
                    collectedPoints =+ points;
                    System.out.println("You got all the x2s and x3s!");
                    System.out.println("Total collected points: " + collectedPoints);
                    System.out.printf("%nAdvancing to level " + (level+1) + "%n");
                }   else {
                    lives--;
                    level--;
                    System.out.println("You have " + lives + " lives remaining.");
                    if(lives != 0) {
                        System.out.printf("%nRestarting level...%n");
                    }   else {
                        int runPoints = collectedPoints + points;
                        System.out.printf("%nYou ended with " + runPoints + " points!%n");
                    }
                }
            }while(lives != 0);

        }   else if(answer.equalsIgnoreCase("N")) { //exit app if they said no
            System.out.println("Exiting app.");
        }   else { //if they are stupid
            System.out.println("ok");
        }

        scanner.close();

    }

    public static int[] guessCell(Scanner scanner, ArrayList<int[]> flippedTiles) {
        int row, column;
        boolean valid = true;

        //ask user for their guess
		do {
		System.out.printf("Enter row (1-5): ");
		row = scanner.nextInt() - 1;
		System.out.printf("Enter column (1-5): ");
		column = scanner.nextInt() - 1;
        System.out.println();
		
		if((row < 0 || row > 4) || (column < 0 || column > 4)) {
			System.out.printf("%nPlease make sure your inputs are between 1 and 5%n");
			System.out.println();
			valid = false;
		}	else if(isFlipped(flippedTiles, row, column)) {
                System.out.printf("%nThis tile has already been flipped.%n");
			    valid = false;
		}   else {
                valid = true;
        }
		}	while(valid == false);

        int[] tile = {row, column};
        
        return tile;
    }

	public static int checkGuess(int[] tile, ArrayList<int[]> flippedTiles, int[][] grid, int points) {
        //put guess into flippedTiles
        flippedTiles.add(tile);

        //get guess coordinates
		int row = tile[0];
		int column = tile[1];

        int number = 1; //return number that they flip
		
        if(grid[row][column] == 0) {    //check if the tile is a voltorb
            System.out.printf("You hit a voltorb!%n");   //if voltorb hit
            number = 0;
        }   else if(grid[row][column] == 1) {   //if 1 is hit
            number = 1;
        }   else if(grid[row][column] == 2) {
            System.out.printf("You hit a 2!%n");   //if 2 is hit
            number = 2;
        }   else if(grid[row][column] == 3) {     //if 3 is hit
            System.out.printf("You hit a 3!%n");
            number = 3;
        }

        return number;
	}

    public static int updatePoints(int number, int points) {
        if(points == 0) {
            points =+ number;
        }   else if(number == 1) {
            if(points == 0) {
                points = points + number;
            }
        }   else {
            points = points * number;
        }

        System.out.println("Current points: " + points);

        return points;
    }
}