public class rngTables {

    static int[][] level1 = {
        {3, 1, 6},  //2's, 3's, bombs
        {0, 3, 6},
        {5, 0, 6},
        {2, 2, 6},
        {4, 1, 6},
    };

    static int[][] level2 = {
        {1, 3, 7},
        {6, 0, 7},
        {3, 2, 7},
        {0, 4, 7},
        {5, 1, 7},
    };

    static int[][] level3 = {
        {2, 3, 8},
        {7, 0, 8},
        {4, 2, 8},
        {1, 4, 8},
        {5, 1, 7},
    };

    static int[][] level4 = {
        {3, 3, 8},
        {0, 5, 8},
        {8, 0, 10},
        {5, 2, 10},
        {2, 4, 10},
    };

    static int[][] level5 = {
        {7, 1, 10},
        {4, 3, 10},
        {1, 5, 10},
        {9, 0, 10},
        {6, 2, 10},
    };

    static int[][] level6 = {
        {3, 4, 10},
        {0, 6, 10},
        {8, 1, 10},
        {5, 3, 10},
        {2, 5, 10},
    };

    static int[][] level7 = {
        {7, 2, 10},
        {4, 4, 10},
        {1, 6, 13},
        {9, 1, 13},
        {6, 3, 10},
    };

    static int[][] level8 = {
        {0, 7, 10},
        {8, 2, 10},
        {5, 4, 10},
        {2, 6, 10},
        {7, 3, 10},
    };

    static int[][][] rngTables = {
        level1,
        level2,
        level3,
        level4,
        level5,
        level6,
        level7,
        level8
    };
    
}
