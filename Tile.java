public class Tile{
    private int xPos;
    private int yPos;
    private boolean hasMine;
    private boolean isFlagged;
    private boolean isRevealed;


    public Tile(int x, int y){
        xPos = x;
        yPos = y;
    }

    public boolean getTileState() {
        return hasMine; 
    }

    public boolean getTileRevealedState() {
        return isRevealed; 
    }

    public void setTileRevealedState() {
        isRevealed = true; 
    }

}