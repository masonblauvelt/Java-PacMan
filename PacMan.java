import java.awt.*;

public class PacMan{
    private int row;
    private int col;
    private int size = 25;
    private int mouthDirection = 30; //for the mouth
    private int rowChange = 0;
    private int colChange = 0;
    private int nextRowChange = 0;
    private int nextColChange = 0;

    /**
     * constructor for pacman
     * @param row
     * @param col
     */
    public PacMan(int row, int col){
        this.row = row;
        this.col=col;
    }

    /**
     * draws pacman
     * @param g
     */
    public void draw(Graphics g){
        g.setColor(Color.YELLOW);
        g.fillArc(col*size,row*size,size,size,mouthDirection,300);
    }

    /**
     * sets the direction
     * @param rowChange
     * @param colChange
     */
    public void setDirection(int rowChange,int colChange){
        nextRowChange = rowChange;
        nextColChange=colChange;
    }

    /**
     * moves pacman
     * @param board
     */
    public void move(GameBoard board){
        int newRow = row+nextRowChange;
        int newCol = col+nextColChange;

        if(board.isWalkable(newRow,newCol)) {//checks if new spot is walkable
            rowChange = nextRowChange;
            colChange = nextColChange;
        }
        newRow = rowChange + row;
        newCol = colChange + col;
            if(board.isWalkable(newRow,newCol)) {//checks row and column are valid
                row = newRow;
                col = newCol;
                if (rowChange == -1) { //if up move mouth
                    mouthDirection = 120;
                } else if (rowChange == 1) { //if down move mouth down
                    mouthDirection = 300;
                } else if (colChange == -1) { //if left move mouth left
                    mouthDirection = 210;
                } else if (colChange == 1) { //if right move mouth right
                    mouthDirection = 30;
                }
            }
    }

    /**
     * resets pacman
     */
    public void reset(){
        row = 7;
        col = 10;

        rowChange=0;
        colChange=0;

        nextColChange=0;
        nextRowChange=0;

        mouthDirection=30;
    }

    /**
     * resets his position
     * @param row
     * @param col
     */
    public void resetPosition(int row,int col){
        this.row=row;
        this.col=col;

        rowChange=0;
        colChange=0;

        nextRowChange=0;
        nextColChange=0;
    }
    //getters
    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

}
