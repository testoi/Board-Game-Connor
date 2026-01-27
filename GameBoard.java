public class GameBoard{
    private int width;
    private int height;
    private int minesLeft;
    private Tile[][] grid;

    //Constructor to set up the board size
    public GameBoard(int w, int h) {
        width = w;
        height = h;
        minesLeft = 0;
        grid = new Tile[height][width];
        //TODO FIGURE OUT HOW TO CREATE & ASSIGN TILES TO GRID

        for (int i = 0; i < h; i++){
            for (int j = 0; j < w; j++){
                grid[i][j] = new Tile(i,j);
            }
        }
        
        /* 
        inside tile class
        tile creator will have math.random
        mine
        to create mine
        while creating mine
        if mine is created
        then totalmines += 1
        */
    }

    public void displayGrid() {

    }
    //Method for clicking a cell
    public void digCell(int i, int j){
        if (!(grid[i][j].getTileRevealedState())){
            if (grid[i][j].getTileState()){
                
            }

        }

    }
    
    
    /*public boolean digCell(int i, int j){
        if (!(grid[i][j].getTileRevealedState())){
            if (grid[i][j].getTileState()){
                return true;
            }
            else{
                return false;
            }
        }
        else {
            return false;
        }
    }

    */
    // Method for placing a flag
    public void markCell(int i, int j){

    }
    //Returns an int based on neighboring mines
    public int computeAdjacent(int i, int j) {
        return 0; //TODO this method
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}