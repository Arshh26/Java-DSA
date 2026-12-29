public class IslandParameter {
    public static void main(String[]args) {
        int[][] grid = {
            {0, 1, 0, 0},
            {1, 1, 1, 0},
            {0, 1, 0, 0},
            {1, 1, 0, 0}
        };
        
        int result = land(grid);
        System.out.println(result);
    }

    public static int land(int[][] grid) {
        int rows = grid.length;
        int columns= grid[0].length;
        int parameter = 0;

        for(int i=0; i<rows; i++) {
            for(int j=0; j<columns; j++) {
                if(grid[i][j]==1) {
                    if(i==0 || grid[i-1][j]==0) parameter++;
                    if(i==rows-1 || grid[i+1][j]==0) parameter++;
                    if(j==0 || grid[i][j-1]==0) parameter++;
                    if(j==columns-1 || grid[i][j+1]==0) parameter++;
                }
            }
        }
        return parameter;
    }
}