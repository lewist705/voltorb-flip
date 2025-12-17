import java.util.ArrayList;
import java.util.Random;

public class grid extends rngTables {

    public static int[] patternSelector(int level) {
        //random
        Random random = new Random();

        //grab tile table for current level
        int[][] rngTable = rngTables[level - 1];

        //pick a random tile pattern from the tile table
        int tilePattern[] = rngTable[random.nextInt(rngTable.length)];

        // for(int i = 0; i < 3; i++) {
        //     System.out.print(tilePattern[i]);
        // }

        return tilePattern;
    }

    public static int[] initializeGrid(int[][] grid, int level) {
        //random
        Random random = new Random();

        int[] tilePattern = patternSelector(level);
        
        //preset all tiles to 1
        for(int i = 0; i < 5; i++) {
            for(int j = 0; j < 5; j++) {
                grid[i][j] = 1;
            }
        }

        //set voltorb tiles (0's)
        for(int i = 0; i < tilePattern[2]; i++) {
            int x = random.nextInt(5);
            int y = random.nextInt(5);

            if(grid[x][y] == 0) {
                i--;
            }   else {
                grid[x][y] = 0;
            }
        }

        //set x2 tiles
        for(int i = 0; i < tilePattern[0]; i++) {
            int x = random.nextInt(5);
            int y = random.nextInt(5);

            if(grid[x][y] == 0 || grid[x][y] == 2) {
                i--;
            }   else {
                grid[x][y] = 2;
            }
        }

        //set x3 tiles
        for(int i = 0; i < tilePattern[1]; i++) {
            int x = random.nextInt(5);
            int y = random.nextInt(5);
            if(grid[x][y] == 0 || grid[x][y] == 2 || grid[x][y] == 3) {
                i--;
            }   else {
                grid[x][y] = 3;
            }
        }

        //calculate info tiles
        int pts, bombs;

        //calculate points and bombs for each row
        for(int i = 0; i < 5; i++) {
            pts = 0;
            bombs = 0;
            for(int j = 0; j < 5; j++) {
            if(grid[i][j] > 0) {
                pts += grid[i][j];
            }   else {
                bombs++;
            }
            }
            grid[i][5] = pts;
            grid[i][6] = bombs;
        }

        //calculate points and bombs for each column
            for(int j = 0; j < 5; j++) {
            pts = 0;
            bombs = 0;
            for(int i = 0; i < 5; i++) {
            if(grid[i][j] > 0) {
                pts += grid[i][j];
            }   else {
                bombs++;
            }
            grid[5][j] = pts;
            grid[6][j] = bombs;
            }
        }

        return tilePattern;
    }

    public static boolean isFlipped(ArrayList<int[]> flippedTiles, int row, int column) {
        if(flippedTiles != null) {
            for(int i = 0; i < flippedTiles.size(); i++) {
                int[] tile = flippedTiles.get(i);
                if(tile[0] == row && tile[1] == column) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void printGrid(int[][] grid, ArrayList<int[]> flippedTiles) {
        //print grid
        System.out.println();
        for(int i = 0; i < 7; i++) {    //rows
            if(i == 5) {        //separates grid row from info row
                System.out.println(" |  |  |  |  |");
            }
            for(int j = 0; j < 7; j++) {    //columns
                if(j == 5 && i < 5) {            //separates grid column from info column
                    System.out.print("--");
                }
                if(i >= 5 && j >= 5) {        //prints all tiles but the bottom right useless ones
                    System.out.print(" ");
                }   else {
                    if(isFlipped(flippedTiles, i, j)) {     //checks and prints if grid tile has been checked
                        System.out.print("[" + grid[i][j] + "]");
                    }   else if(j < 5 && i < 5) {       //prints empty grid tile
                        System.out.print("[ ]");        
                    }   else {      //prints info tiles
                        System.out.print("[" + grid[i][j] + "]");
                    }
                }
            }
            System.out.println();   //separates rows
        }
        System.out.println();   //separates grid from next line

        // // TESTING PURPOSES (shows numbers on tiles)
		// System.out.println();
        // for(int i = 0; i < 7; i++) {
        //     if(i == 5) {
        //     System.out.println(" |  |  |  |  |");
        //     }          
		//      for(int j = 0; j < 7; j++) { 
        //         if(i < 5 && j == 5) {
        //             System.out.print("--");
        //         }
        //         if(i >= 5 && j >= 5) {
        //             System.out.print(" ");
        //         }   else if(j == 5) {
        //             System.out.print("[" + grid[i][j] + " ");
        //         }   else if(j == 6) {
        //             System.out.print(grid[i][j] + "]");
        //         }
        //             else {
        //             System.out.print("[" + grid[i][j] + "]");
        //         }
		// 	}             
		// 	System.out.println();            
        // }
        // System.out.println();
    }

    public static boolean checkBoard(int[] tilePattern, int[][] grid, ArrayList<int[]> flippedTiles) {
        boolean win = false;
        int count2 = 0;
        int count3 = 0;
        int numberOfTwos = tilePattern[0];
        int numberOfThrees = tilePattern[1];

        for(int i = 0; i < flippedTiles.size(); i++) {
            int[] tile = flippedTiles.get(i);
            int number = grid[tile[0]][tile[1]];
            if(number == 2) {
                count2++;
            }   else if(number == 3) {
                count3++;
            }
        }

        if(count2 == numberOfTwos && count3 == numberOfThrees) {
            win = true;
        }   else {
            win = false;
        }

        return win;
    }
 
    public static void revealGrid(int[][] grid) {
		System.out.println();
        for(int i = 0; i < 7; i++) {
            if(i == 5) {
            System.out.println(" |  |  |  |  |");
            }          
		     for(int j = 0; j < 7; j++) { 
                if(i < 5 && j == 5) {
                    System.out.print("-");
                }
                if(i >= 5 && j >= 5) {
                    System.out.print(" ");
                }   else if(j == 5) {
                    System.out.print("[" + grid[i][j] + " ");
                }   else if(j == 6) {
                    System.out.print(grid[i][j] + "]");
                }
                    else {
                    System.out.print("[" + grid[i][j] + "]");
                }
			}             
			System.out.println();            
        }
        System.out.println();
    }
    
}
